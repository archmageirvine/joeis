package irvine.oeis.a164;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A164716 Consider the Kaprekar map n-&gt;K(n) defined in A151949. Sequence gives numbers belonging to cycles, including fixed points.
 * including fixed points.
 * @author Gregory Morse
 */
public class A164716 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A164716() {
    super(10, 0, false, false);
  }
}
