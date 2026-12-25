package irvine.oeis.a167;

import irvine.oeis.base.DigitSequence;

/**
 * A167501 Sequence of bits in A167500 (= list of nonzero bits in this sequence, when written in binary).
 * @author Gregory Morse
 */
public class A167501 extends DigitSequence {

  /** Construct the sequence. */
  public A167501() {
    super(new A167502());
  }
}
