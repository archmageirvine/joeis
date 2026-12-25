package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.CatalanQPolynomials;
import irvine.oeis.LambdaSequence;

/**
 * A275213 The largest coefficients of the extended q-Catalan polynomials which are defined in A274886.
 * @author Gregory Morse
 */
public class A275213 extends LambdaSequence {

  /** Construct the sequence. */
  public A275213() {
    super(0, n -> CatalanQPolynomials.extended(Math.toIntExact(n)).stream().max(Z::compareTo).orElseThrow());
  }
}
