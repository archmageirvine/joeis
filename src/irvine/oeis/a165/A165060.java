package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165060 Consider the base-6 Kaprekar map n-&gt;K(n) defined in A165051. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165060 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165060() {
    super(6, 0, true, false);
  }
}
