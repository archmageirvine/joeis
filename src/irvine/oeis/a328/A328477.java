package irvine.oeis.a328;

import irvine.factor.util.FactorUtils;
import irvine.factor.util.PrimorialFactors;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328477 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A328469(A276086(i)) = A328469(A276086(j)) for all i, j.
 * @author Gregory Morse
 */
public class A328477 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328477() {
    super(0, new LambdaSequence(0, n -> PrimorialFactors.fromDigits(Z.valueOf(n)).leastPrimeFactor()),
      new LambdaSequence(0, n -> FactorUtils.signatureToZ(PrimorialBase.primorialBaseList(Z.valueOf(n))
        .stream().filter(d -> !d.isZero()).mapToInt(Z::intValueExact).sorted().toArray())));
  }
}
