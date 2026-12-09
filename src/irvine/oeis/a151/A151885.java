package irvine.oeis.a151;

import irvine.oeis.ToothpickToggleSequence;

/**
 * A151885 Similar to the original toothpick sequence A139250, except that the rule is now: a toothpick changes state if its midpoint is adjacent to exactly one ON toothpick.
 * state if its midpoint is adjacent to exactly one ON toothpick.
 * @author Gregory Morse
 */
public class A151885 extends ToothpickToggleSequence {

  /** Construct the sequence. */
  public A151885() {
    super(Mode.TOTAL);
  }
}
