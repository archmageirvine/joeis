package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.MexSequence;

/**
 * A361640 a(0) = 0, a(1) = 1; thereafter let b be the least power of 2 that does not appear in the binary expansions of a(n-2) and a(n-1), then a(n) is the smallest multiple of b that is not yet in the sequence.
 * @author Gregory Morse
 */
public class A361640 extends Sequence0 {

  private final MexSequence mSeq = new MexSequence(0, (s, n) -> {
    final int shift = s.previous().or(s.a(n - 2)).add(1).getLowestSetBit();
    Z k = s.mex().subtract(1).shiftRight(shift).add(1).shiftLeft(shift);
    while (s.contains(k)) {
      k = k.add(Z.ONE.shiftLeft(shift));
    }
    return k;
  }, "0, 1");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
