package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a008.A008621;

/**
 * A195081 Inverse permutation of A195080; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195081 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195081() {
    super(new A008621().skip(1), Mode.INVERSE);
  }
}
