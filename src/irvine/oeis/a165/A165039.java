package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165039 Consider the base-5 Kaprekar map n-&gt;K(n) defined in A165032. Sequence gives numbers belonging to cycles of length greater than 1.
 * cycles of length greater than 1.
 * @author Gregory Morse
 */
public class A165039 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165039() {
    super(5, -1, false, false);
  }
}
