/*
 * Copyright (c) 2026, AoceanP <https://github.com/AoceanP>
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.combatxptracker;

import java.util.concurrent.TimeUnit;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 * WHAT: Tests for 2.5.3, the slow Slayer tab log.
 * FUNCTION: Checks that a timed step only names itself when it was slow.
 * WHY: Issue #3 (a Slayer tab freeze) can't be reproduced, so the log line has to name the right card.
 * PRE: None.
 * POST: Nothing changes.
 * RETURN: Nothing.
 * THROWS: Nothing.
 */
public class Release253Test
{
	private static final long QUICK_STEP_NANOS = TimeUnit.MILLISECONDS.toNanos(10);
	private static final long SLOW_STEP_NANOS = TimeUnit.MILLISECONDS.toNanos(2_000);

	/**
	 * WHAT: A quick step adds nothing; a slow one adds its name and time.
	 * FUNCTION: Notes a 10 ms step, then a 2 second one, with no clock involved so it can't be flaky.
	 * WHY: Only slow cards should show up in the warning.
	 * PRE: None.
	 * POST: Nothing changes.
	 * RETURN: Nothing.
	 * THROWS: AssertionError when the wrong steps are named.
	 */
	@Test
	public void onlySlowStepsAreNamed()
	{
		StringBuilder slow = new StringBuilder();
		SlayerView.note(slow, "status", QUICK_STEP_NANOS);
		assertEquals("", slow.toString());
		SlayerView.note(slow, "guide", SLOW_STEP_NANOS);
		assertEquals(" guide=2000ms", slow.toString());
	}
}
