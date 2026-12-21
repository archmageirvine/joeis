package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A261355 Numbers n such that the denominator of the harmonic mean of Omega(n) and tau(n) is prime.
 * @author Gregory Morse
 */
public class A261355 extends FilterSequence {

  /** Construct the sequence. */
  public A261355() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.BIG_OMEGA.z(n).multiply(2).multiply(Functions.SIGMA.z(0, n)),
        Functions.BIG_OMEGA.z(n).add(Functions.SIGMA.z(0, n))).den().isProbablePrime());
  }
}
