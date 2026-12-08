package irvine.oeis.a151;

import irvine.oeis.ToothpickToggleSequence;

/**
 * A151888 Net increase in number of ON toothpicks at generation n in A151885.
 * @author Gregory Morse
 */
public class A151888 extends ToothpickToggleSequence {

  /** Construct the sequence. */
  public A151888() {
    super(Mode.NET);
  }
}
