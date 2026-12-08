package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165037 Consider the base-5 Kaprekar map n-&gt;K(n) defined in A165032. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A165037 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165037() {
    super(5, 0, false, false);
  }
}
