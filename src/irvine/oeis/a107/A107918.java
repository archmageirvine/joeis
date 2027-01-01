package irvine.oeis.a107;

import irvine.math.ContinuedFractionUtils;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A107918 Length of continued fraction for the harmonic mean of n and n-th prime.
 * @author Gregory Morse
 */
public class A107918 extends LambdaSequence {

  /** Construct the sequence. */
  public A107918() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      final Q q = new Q(p.multiply(n).multiply2(), p.add(n));
      return Z.valueOf(ContinuedFractionUtils.continuedFraction(q).size());
    });
  }
}
