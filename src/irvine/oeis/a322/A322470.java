package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.transform.Stirling1TransformSequence;

/**
 * A322470 Expansion of e.g.f. 1/(1 + log(1 + x)/(1 + log(1 + x)^2/(1 + log(1 + x)^3/(1 + ...)))), a continued fraction.
 * @author Gregory Morse
 */
public class A322470 extends Stirling1TransformSequence {
  private boolean mFirst = true;

  /** Construct the sequence. */
  public A322470() {
    super(0, terms(), 0);
  }

  private static LambdaSequence terms() {
    final ContinuedFractionSeries s = new ContinuedFractionSeries(k -> k, k -> Polynomial.create(-1), k -> 0);
    return new LambdaSequence(0, n -> Functions.FACTORIAL.z(n).multiply(s.coeff(n)));
  }

  @Override
  public Z next() {
    final Z value = super.next();
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return value;
  }
}
