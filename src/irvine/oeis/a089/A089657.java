package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089657 Let g[n]=Floor[Prime[n]-n)/((n-PrimePi[n])], then a(n) = Floor[(Prime[n]+g[n]*PrimePi[n])/(1+g[n]).
 * @author Gregory Morse
 */
public class A089657 extends LambdaSequence {

  /** Construct the sequence. */
  public A089657() {
    super(1, n ->
      new Q(Functions.PRIME.z(n).add(new Q(Functions.PRIME.z(n).subtract(n), Z.valueOf(n)
        .subtract(Functions.PRIME_PI.z(n))).floor().multiply(Functions.PRIME_PI.z(n))),
        new Q(Functions.PRIME.z(n).subtract(n), Z.valueOf(n).subtract(Functions.PRIME_PI.z(n))).floor()
        .add(1)).floor());
  }
}
