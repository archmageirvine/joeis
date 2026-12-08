package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165076 Consider the base-7 Kaprekar map n-&gt;K(n) defined in A165071. Sequence gives numbers belonging to cycles, including fixed points.
 * cycles, including fixed points.
 * @author Gregory Morse
 */
public class A165076 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165076() {
    super(7, 0, false, false);
  }
}
