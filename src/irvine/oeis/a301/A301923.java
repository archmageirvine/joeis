package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A301923 Expansion of e.g.f. 1/(1 + (exp(x) - 1)/(1 + (exp(x) - 1)^2/(1 + (exp(x) - 1)^3/(1 + ...)))), a continued fraction.
 * @author Gregory Morse
 */
public class A301923 extends Stirling2TransformSequence {

  /** Construct the sequence. */
  public A301923() {
    super(0, terms(), 0);
  }

  private static LambdaSequence terms() {
    final ContinuedFractionSeries s = new ContinuedFractionSeries(k -> k, k -> Polynomial.create(-1), k -> 0);
    return new LambdaSequence(0, n -> Functions.FACTORIAL.z(n).multiply(s.coeff(n)));
  }
}
