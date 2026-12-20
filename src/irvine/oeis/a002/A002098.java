package irvine.oeis.a002;

import irvine.math.predicate.Predicates;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A002098 G.f.: 1/Product_{k&gt;=1} (1-prime(k)*x^prime(k)).
 * @author Sean A. Irvine
 */
public class A002098 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A002098() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sumdiv(n, d -> Predicates.PRIME.is(d) ? Z.valueOf(d).pow(n / d + 1) : Z.ZERO)));
  }
}
