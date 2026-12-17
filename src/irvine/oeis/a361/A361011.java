package irvine.oeis.a361;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A361011 Decimal expansion of conventional value of ampere-90 (A_{90}).
 * @author Georg Fischer
 */
public class A361011 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A361011() {
    super(new BigDecimal("483597.9E9").multiply(new BigDecimal("25812.807")).multiply(new BigDecimal("1.602176634E-19")).divide(BigDecimal.valueOf(2)));
  }
}
