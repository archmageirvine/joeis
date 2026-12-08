package irvine.oeis.a164;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A164718 Consider the Kaprekar map n-&gt;K(n) defined in A151949. Sequence gives least elements of each cycle, including fixed points.
 * including fixed points.
 * @author Gregory Morse
 */
public class A164718 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A164718() {
    super(10, 0, true, false);
  }
}
