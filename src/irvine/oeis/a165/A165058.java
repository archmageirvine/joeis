package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165058 Consider the base-6 Kaprekar map n-&gt;K(n) defined in A165051. Sequence gives numbers belonging to cycles of length greater than 1.
 * cycles of length greater than 1.
 * @author Gregory Morse
 */
public class A165058 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165058() {
    super(6, -1, false, false);
  }
}
