package irvine.oeis.a070;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A070064 Decimal expansion of the molar gas constant R according to the 2019 SI system in units J mol^-1 K^-1.
 * @author Sean A. Irvine
 */
public class A070064 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A070064() {
    super(new BigDecimal("1.380649E-23").multiply(new BigDecimal("6.02214076E23")));
  }
}
