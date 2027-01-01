package irvine.oeis.a332;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A332022 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, n and a(n) have no common term in their Zeckendorf representations.
 * @author Gregory Morse
 */
public class A332022 extends GreedyIndexedSequence {

  private final List<Z> mBits = new ArrayList<>();

  /** Construct the sequence. */
  public A332022() {
    this(0);
  }

  protected A332022(final int offset) {
    super(offset, offset);
  }

  protected final Z bits(final int n) {
    while (mBits.size() <= n) {
      mBits.add(Zeckendorf.encode(Z.valueOf(mBits.size())));
    }
    return mBits.get(n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return n == 0 || bits(n).and(bits(k)).isZero();
  }
}
