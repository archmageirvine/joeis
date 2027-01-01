package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A176371 Primes p such that reversal(p) - 13 is a square.
 * @author Gregory Morse
 */
public class A176371 extends Sequence1 {

  private final int mBase;
  private final int mShift;
  private final TreeSet<Z> mTerms = new TreeSet<>();
  private Z mLimit = Z.ONE;
  private Z mRoot = Z.ZERO;

  protected A176371(final int base, final int shift) {
    mBase = base;
    mShift = shift;
    // The binary reversal of 2 drops a trailing zero and leaves the square 1.
    if (base == 2 && shift == 0) {
      mTerms.add(Z.TWO);
    }
  }

  /** Construct the sequence. */
  public A176371() {
    this(10, 13);
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      // Reversal preserves length for primes not dividing the base.
      mLimit = mLimit.multiply(mBase);
      while (true) {
        final Z v = mRoot.square().add(mShift);
        if (v.compareTo(mLimit) >= 0) {
          break;
        }
        mRoot = mRoot.add(1);
        if (v.mod(mBase) != 0) {
          final Z p = Functions.REVERSE.z(mBase, v);
          if (p.isProbablePrime()) {
            mTerms.add(p);
          }
        }
      }
    }
    return mTerms.pollFirst();
  }
}
