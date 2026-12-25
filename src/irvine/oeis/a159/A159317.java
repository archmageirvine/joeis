package irvine.oeis.a159;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A159317 a(n)/2^(n^2) is the coefficient of x^n/n! in F(x)^(1/2^n) where F(x) is the e.g.f. of A159315.
 * @author Gregory Morse
 */
public class A159317 extends LambdaSequence {
  /** Construct the sequence. */
  public A159317() {
    this(new CoupledRowEgfs());
  }

  private A159317(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.binary(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
