package irvine.oeis.a023;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A023882 Expansion of g.f.: 1/Product_{n&gt;0} (1 - n^n * x^n).
 * @author Sean A. Irvine
 */
public class A023882 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A023882() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sumdiv(n, d -> Z.valueOf(d).pow(n + 1))));
  }
}
