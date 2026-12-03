package irvine.oeis.a286;

import irvine.oeis.FilterSequence;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.FactorialBaseRestrictedDigitsSequence;

/**
 * A286590 Numbers that are divisible by the product of their factorial base digits (A208575).
 * @author Gregory Morse
 */
public class A286590 extends FilterSequence {

  /** Construct the sequence. */
  public A286590() {
    super(1, new FactorialBaseRestrictedDigitsSequence(1, false, (digits, position) -> (digits[position] & 1) != 0), n -> n.mod(FactorialBaseDigits.digitProduct(n)).isZero());
  }
}
