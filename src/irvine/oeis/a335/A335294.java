package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A335294 a(n) = pi(n) - pi(Sum_{k=1..n-1} a(k)) with a(1) = 1, where pi() is the prime counting function A000720.
 * @author Gregory Morse
 */
public class A335294 extends Sequence1 {

  private long mN = 0;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final Z t = ++mN == 1 ? Z.ONE : Functions.PRIME_PI.z(mN).subtract(Functions.PRIME_PI.z(mSum));
    mSum = mSum.add(t);
    return t;
  }
}
