package irvine.oeis.a321;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A321984 Decimal expansion of number of kilograms (kg) in 1 international avoirdupois ounce (oz).
 * @author Georg Fischer
 */
public class A321984 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A321984() {
    super(new BigDecimal("0.45359237").divide(BigDecimal.valueOf(16)));
  }
}
