package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165017 Consider the base-4 Kaprekar map n-&gt;K(n) defined in A165012. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A165017 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165017() {
    super(4, 0, false, false);
  }
}
