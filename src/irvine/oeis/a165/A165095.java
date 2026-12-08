package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165095 Consider the base-8 Kaprekar map n-&gt;K(n) defined in A165090. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A165095 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165095() {
    super(8, 0, false, false);
  }
}
