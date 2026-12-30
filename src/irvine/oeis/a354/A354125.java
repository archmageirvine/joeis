package irvine.oeis.a354;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.MexSequence;

/**
 * A354125 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the binary expansions of a(n) and a(n + a(n)) have no 1's in common.
 * @author Gregory Morse
 */
public class A354125 extends Sequence0 {

  private final Map<Z, Z> mMasks = new HashMap<>();
  private final MexSequence mSeq = new MexSequence(0, (s, n) -> {
    final Z mask = mMasks.remove(Z.valueOf(n));
    final Z k = mask == null ? s.mex() : s.mex(v -> v.and(mask).isZero());
    mMasks.merge(k.add(n), k, Z::or);
    return k;
  }, "0");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
