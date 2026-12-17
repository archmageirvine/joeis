package irvine.oeis.a360;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A360178 Decimal expansion of the molar Planck constant (N_A*h) according to the 2019 SI system in units J / (Hz*mol).
 * @author Georg Fischer
 */
public class A360178 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A360178() {
    super(new BigDecimal("6.62607015E-34").multiply(new BigDecimal("6.02214076E23")));
  }
}
