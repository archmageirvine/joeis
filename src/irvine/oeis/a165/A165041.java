package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165041 Consider the base-5 Kaprekar map n-&gt;K(n) defined in A165032. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165041 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165041() {
    super(5, 0, true, false);
  }
}
