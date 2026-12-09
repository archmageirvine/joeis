package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a347.A347381;

/**
 * A374200 a(n) is the minimum value of A347381 that it obtains among the unitary divisors of n larger than 1, where A347381 is the distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940). By convention a(1) = 0.
 * A347381 is the distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940). By
 * convention a(1) = 0.
 * @author Gregory Morse
 */
public class A374200 extends CachedSequence {

  /** Construct the sequence. */
  public A374200() {
    this(new CachedSequence(1, new A347381()::a));
  }

  private A374200(final CachedSequence distance) {
    super(1, n -> {
      Z min = distance.a(n);
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.isOne() || d.equals(n) || !d.gcd(n.divide(d)).isOne()) {
          continue;
        }
        final Z value = distance.a(d);
        min = min == null ? value : min.min(value);
        if (min.isZero()) {
          return Z.ZERO;
        }
      }
      return min == null ? Z.ZERO : min;
    });
  }
}
