package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165019 Consider the base-4 Kaprekar map n-&gt;K(n) defined in A165012. Sequence gives numbers belonging to cycles of length greater than 1.
 * cycles of length greater than 1.
 * @author Gregory Morse
 */
public class A165019 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165019() {
    super(4, -1, false, false);
  }
}
