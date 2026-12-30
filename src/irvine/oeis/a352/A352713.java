package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.MexSequence;

/**
 * A352713 Lexicographically earliest sequence of distinct nonnegative integers such that the binary expansions of two consecutive terms have no common 1, and the least value not yet in the sequence appears as soon as possible.
 * @author Gregory Morse
 */
public class A352713 extends Sequence0 {

  private final MexSequence mSeq = new MexSequence(0, (s, n) -> {
    if (s.previous().and(s.mex()).isZero()) {
      return s.mex();
    }
    final Z mask = s.previous().or(s.mex());
    Z k = s.mex();
    do {
      final Z overlap = k.and(mask);
      final int bit = overlap.isZero() ? -1 : overlap.getLowestSetBit();
      k = bit < 0 ? k.add(1) : k.shiftRight(bit).add(1).shiftLeft(bit);
    } while (!k.and(mask).isZero() || s.contains(k));
    return k;
  }, "0");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
