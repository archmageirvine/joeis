package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.BitSet;

/**
 * A330636 Lexicographically earliest sequence of positive terms such that for any n &gt; 0 and k &gt; 0, a(n+k) &lt;&gt; floor(k/a(n)).
 * @author Gregory Morse
 */
public class A330636 extends Sequence1 {

  private final ArrayList<Integer> mTerms = new ArrayList<>();
  private final boolean mSquare;

  protected A330636(final boolean square) {
    mSquare = square;
  }

  /** Construct the sequence. */
  public A330636() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    final BitSet seen = new BitSet();
    for (int k = 1; (mSquare ? (long) k * k : k) <= n; ++k) {
      seen.set(k / mTerms.get(n - (mSquare ? k * k : k)));
    }
    final int t = seen.nextClearBit(1);
    mTerms.add(t);
    return Z.valueOf(t);
  }
}
