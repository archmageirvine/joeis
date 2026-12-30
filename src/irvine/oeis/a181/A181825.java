package irvine.oeis.a181;

import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181825 Members of A025487 whose prime signature is self-conjugate (as a partition).
 * @author Gregory Morse
 */
public class A181825 extends Sequence1 {

  // Append diagonal hooks in order. A hook in row r ending at column k
  // contributes p_r^(k-r+1) for its row and p_(r+1) ... p_k for its column.
  private final TreeMap<Z, int[]> mQueue = new TreeMap<>();
  private int mWidth = 0;
  private Z mNext = Z.ONE;

  @Override
  public Z next() {
    if (mQueue.isEmpty() || mNext.compareTo(mQueue.firstKey()) < 0) {
      final Z res = mNext;
      mQueue.put(res, new int[] {2, mWidth});
      mNext = Functions.PRIMORIAL_COUNT.z(mWidth + 1).shiftLeft(mWidth);
      ++mWidth;
    }
    final Z res = mQueue.firstKey();
    final int[] state = mQueue.remove(res);
    final int r = state[0];
    final Z prime = Functions.PRIME.z(r);
    Z term = res.multiply(prime);
    for (int k = r; k <= state[1]; ++k) {
      mQueue.put(term, new int[] {r + 1, k});
      term = term.multiply(prime).multiply(Functions.PRIME.z(k + 1));
    }
    return res;
  }
}
