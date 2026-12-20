package irvine.oeis.a257;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A257769 Perfect hyper-5 powers: a^^^b, where b &lt;&gt; 1.
 * @author Georg Fischer
 */
public class A257769 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();

  private static Z tower(final Z base, final Z height) {
    Z t = Z.ONE;
    for (long k = 0; height.compareTo(k) > 0; ++k) {
      if (t.bitLength() > 31) {
        return null; // Even the exponent exceeds the bit-index range.
      }
      t = base.pow(t.intValueExact());
    }
    return t;
  }

  /** Construct the sequence. */
  public A257769() {
    mValues.add(Z.ZERO);
    mValues.add(Z.ONE);
    // For a >= 2 the values increase in both a and b. Start at b = 2.
    for (Z a = Z.TWO; ; a = a.add(1)) {
      final Z first = tower(a, a);
      if (first == null) {
        break;
      }
      for (Z t = first; t != null; t = tower(a, t)) {
        mValues.add(t);
      }
    }
  }

  @Override
  public Z next() {
    if (mValues.isEmpty()) {
      throw new UnsupportedOperationException("Next tower exceeds the bit-index range");
    }
    return mValues.pollFirst();
  }
}
