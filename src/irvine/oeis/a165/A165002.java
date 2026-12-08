package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165002 Consider the base-3 Kaprekar map n-&gt;K(n) defined in A164993. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165002 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165002() {
    super(3, 0, true, false);
  }
}
