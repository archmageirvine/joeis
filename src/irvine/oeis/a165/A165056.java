package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165056 Consider the base-6 Kaprekar map n-&gt;K(n) defined in A165051. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A165056 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165056() {
    super(6, 0, false, false);
  }
}
