package irvine.oeis.a221;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A221363 Decimal expansion of the Pythagorean comma.
 * @author Georg Fischer
 */
public class A221363 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A221363() {
    super(BigDecimal.valueOf(3).pow(12).divide(BigDecimal.valueOf(2).pow(19)));
  }
}
