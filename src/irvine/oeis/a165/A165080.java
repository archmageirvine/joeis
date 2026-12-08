package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165080 Consider the base-7 Kaprekar map n-&gt;K(n) defined in A165071. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165080 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165080() {
    super(7, 0, true, false);
  }
}
