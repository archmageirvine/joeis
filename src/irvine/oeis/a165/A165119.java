package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165119 Consider the base-9 Kaprekar map n-&gt;K(n) defined in A165110. Sequence gives least elements of each cycle, including fixed points.
 * cycle, including fixed points.
 * @author Gregory Morse
 */
public class A165119 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165119() {
    super(9, 0, true, false);
  }
}
