package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165099 Consider the base-8 Kaprekar map n-&gt;K(n) defined in A165090. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165099 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165099() {
    super(8, 0, true, false);
  }
}
