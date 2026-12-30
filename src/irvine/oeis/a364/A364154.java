package irvine.oeis.a364;

import java.util.BitSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A364154 Lexicographically earliest sequence of distinct positive integers such that a(n) is least novel multiple m of the product of all primes less than the greatest prime factor of a(n-1) which do not divide a(n-1); a(1) = 1.
 * @author Gregory Morse
 */
public class A364154 extends LeastUnusedMultipleSequence {

  private final boolean mPair;
  private final boolean mExtend;
  private BitSet mOlder = new BitSet();
  private BitSet mLast = new BitSet();

  protected A364154(final boolean pair, final boolean extend) {
    super(2);
    mPair = pair;
    mExtend = extend;
    mLast.set(2);
  }

  /** Construct the sequence. */
  public A364154() {
    this(false, false);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final BitSet primes = (BitSet) mLast.clone();
    if (mPair) {
      primes.or(mOlder);
    }
    final BitSet missing = new BitSet();
    Z d = Z.ONE;
    int p = 2;
    while (p < primes.length()) {
      if (!primes.get(p)) {
        missing.set(p);
        d = d.multiply(p);
      }
      p = Functions.NEXT_PRIME.i(p);
    }
    if (mExtend && d.isOne()) {
      missing.set(p);
      d = Z.valueOf(p);
    }
    final Z t = multiple(d);
    // Only the multiplier needs factoring; the factors of d are already known.
    for (final Z q : Jaguar.factor(t.divide(d)).toZArray()) {
      missing.set(q.intValueExact());
    }
    mOlder = mLast;
    mLast = missing;
    return t;
  }
}
