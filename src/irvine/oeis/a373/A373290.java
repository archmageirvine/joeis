package irvine.oeis.a373;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373290 a(1) = 1. Thereafter, for n prime a(n) is the smallest composite number not already a term which is not divisible by n, and for n composite a(n) is the smallest prime not already a term, which does not divide n.
 * @author Gregory Morse
 */
public class A373290 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN = 0;
  private int mP = 2;
  private int mC = 4;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final boolean prime = Predicates.PRIME.is(mN);
    int k = prime ? mC : mP;
    while (mUsed.get(k) || Predicates.PRIME.is(k) == prime) {
      ++k;
    }
    if (prime) {
      mC = k;
    } else {
      mP = k;
    }
    while (mUsed.get(k) || Predicates.PRIME.is(k) == prime || Functions.GCD.i(k, mN) != 1) {
      ++k;
    }
    mUsed.set(k);
    return Z.valueOf(k);
  }
}
