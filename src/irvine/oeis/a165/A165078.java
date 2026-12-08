package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165078 Consider the base-7 Kaprekar map n-&gt;K(n) defined in A165071. Sequence gives numbers belonging to cycles of length greater than 1.
 * cycles of length greater than 1.
 * @author Gregory Morse
 */
public class A165078 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165078() {
    super(7, -1, false, false);
  }
}
