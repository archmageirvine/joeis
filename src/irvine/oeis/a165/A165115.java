package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165115 Consider the base-9 Kaprekar map n-&gt;K(n) defined in A165110. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A165115 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165115() {
    super(9, 0, false, false);
  }
}
