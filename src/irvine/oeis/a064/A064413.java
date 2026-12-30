package irvine.oeis.a064;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A064413 EKG sequence (or ECG sequence): a(1) = 1; a(2) = 2; for n &gt; 2, a(n) = smallest number not already used which shares a factor with a(n-1).
 * @author Sean A. Irvine
 */
public class A064413 extends AbstractSequence {

  protected final HashSet<Z> mSeen = new HashSet<>();
  private Z mA = null;
  private final Z mA2; // value of a(2)

  private final Map<Z, Z> mFirst = new HashMap<>();

  /**
   * Smallest allowed multiple of a prime.
   * @param p prime factor
   * @return first candidate
   */
  protected Z firstMultiple(final Z p) {
    return p;
  }

  /** Construct the sequence. */
  public A064413() {
    this(1, 2);
  }

  /**
   * Generic constructor with parameters
   * @param offset first index
   * @param a2 value of a(2)
   */
  public A064413(final int offset, final int a2) {
    super(offset);
    mA2 = Z.valueOf(a2);
  }

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ONE;
      return Z.ONE;
    } else if (Z.ONE.equals(mA)) {
      mSeen.add(mA2);
      mA = mA2;
      return mA;
    }
    // Used multiples stay used, so each prime can resume its previous search.
    Z least = null;
    for (final Z p : Jaguar.factor(mA).toZArray()) {
      Z k = mFirst.getOrDefault(p, firstMultiple(p));
      while (mSeen.contains(k)) {
        k = k.add(p);
      }
      mFirst.put(p, k);
      if (least == null || k.compareTo(least) < 0) {
        least = k;
      }
    }
    mSeen.add(least);
    mA = least;
    return mA;
  }
}
