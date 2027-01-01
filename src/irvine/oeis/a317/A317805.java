package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.function.IntBinaryOperator;

/**
 * A317805 Lexicographically earliest sequence of nonnegative terms such that for any n &gt; 0 and k &gt; 0, a(n) AND a(n + k) &lt;&gt; a(n + 2*k) (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A317805 extends Sequence1 {

  private final ArrayList<Integer> mTerms = new ArrayList<>();
  private final IntBinaryOperator mForbidden;
  private final int mMin;

  protected A317805(final int min, final IntBinaryOperator forbidden) {
    mMin = min;
    mForbidden = forbidden;
  }

  /** Construct the sequence. */
  public A317805() {
    this(0, (a, b) -> a & b);
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    final BitSet seen = new BitSet();
    for (int k = 1; k <= n / 2; ++k) {
      final int v = mForbidden.applyAsInt(mTerms.get(n - 2 * k), mTerms.get(n - k));
      if (v >= mMin) {
        seen.set(v);
      }
    }
    final int t = seen.nextClearBit(mMin);
    mTerms.add(t);
    return Z.valueOf(t);
  }
}
