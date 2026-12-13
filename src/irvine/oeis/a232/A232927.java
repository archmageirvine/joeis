package irvine.oeis.a232;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A232927 a(n) is the smallest k such that the first k primes generate the multiplicative group modulo n.
 * @author Gregory Morse
 */
public class A232927 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private Z mN = Z.TWO;

  /** Construct the sequence. */
  public A232927() {
    super(3);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z phi = Functions.PHI.z(mN);
    final Set<Z> group = new HashSet<>();
    group.add(Z.ONE);
    Z p = Z.ONE;
    long count = 0;
    while (phi.compareTo(Z.valueOf(group.size())) > 0) {
      p = mPrime.nextPrime(p);
      ++count;
      if (p.gcd(mN).isOne()) {
        final Set<Z> previous = new HashSet<>(group);
        for (Z g = p.mod(mN); !group.contains(g); g = g.multiply(p).mod(mN)) {
          for (final Z x : previous) {
            group.add(x.multiply(g).mod(mN));
          }
        }
      }
    }
    return Z.valueOf(count);
  }
}
