package irvine.oeis.a164;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A164998 Consider the base-3 Kaprekar map n-&gt;K(n) defined in A164993. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A164998 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A164998() {
    super(3, 0, false, false);
  }
}
