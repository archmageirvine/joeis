package irvine.oeis.a023;

import irvine.factor.factor.Jaguar;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A023881 Number of partitions in expanding space: sigma(n,q) is the sum of the q-th powers of the divisors of n.
 * @author Sean A. Irvine
 */
public class A023881 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A023881() {
    super(new LambdaSequence(1, n -> Jaguar.factor(n).sigma(n.intValue())));
  }
}
