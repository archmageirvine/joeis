package irvine.oeis.a002;

import java.util.ArrayList;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.CachedSequence;

/**
 * A002987 a(1) = 1; a(2) = 2; a(n) == a(k) (mod n-k) for all 1 &lt; k &lt; n.
 * @author Sean A. Irvine
 */
public class A002987 extends CachedSequence {

  /** Construct the sequence. */
  public A002987() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n);
    }
    // Each smaller modulus divides the lcm of 1,...,n-1. By induction
    // the congruences agree on common factors, so take maximal prime powers.
    final Fast prime = new Fast();
    final ArrayList<Z> mods = new ArrayList<>();
    final ArrayList<Z> residues = new ArrayList<>();
    for (long p = 2; p < n; p = prime.nextPrime(p)) {
      long q = p;
      while (q * p < n) {
        q *= p;
      }
      mods.add(Z.valueOf(q));
      residues.add(a(n - q));
    }
    return ZUtils.chineseRemainderTheorem(residues.toArray(new Z[0]), mods.toArray(new Z[0]));
  }
}
