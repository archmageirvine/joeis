package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165021 Consider the base-4 Kaprekar map n-&gt;K(n) defined in A165012. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165021 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165021() {
    super(4, 0, true, false);
  }
}
