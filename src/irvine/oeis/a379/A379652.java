package irvine.oeis.a379;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A379652 a(1) = 2. For n &gt; 1, a(n) = smallest prime factor of c=2*a(n-1)+1 that is not in {a(1), ..., a(n-1)}; if all prime factors of c are in {a(1), ..., a(n-1)}, then we try the next value of c, which is 2*c+1; and so on.
 * @author Gregory Morse
 */
public class A379652 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private final long mMultiplier;
  private final long mAdd;
  private Z mLast;

  protected A379652(final long start, final long multiplier, final long add) {
    mLast = Z.valueOf(start);
    mMultiplier = multiplier;
    mAdd = add;
  }

  /** Construct the sequence. */
  public A379652() {
    this(2, 2, 1);
  }

  @Override
  public Z next() {
    if (mUsed.isEmpty()) {
      mUsed.add(mLast);
      return mLast;
    }
    while (true) {
      mLast = mLast.multiply(mMultiplier).add(mAdd);
      for (final Z p : Jaguar.factor(mLast).toZArray()) {
        if (mUsed.add(p)) {
          mLast = p;
          return p;
        }
      }
    }
  }
}
