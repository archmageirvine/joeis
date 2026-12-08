package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165000 Consider the base-3 Kaprekar map n-&gt;K(n) defined in A164993. Sequence gives numbers belonging to cycles of length greater than 1.
 * cycles of length greater than 1.
 * @author Gregory Morse
 */
public class A165000 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165000() {
    super(3, -1, false, false);
  }
}
