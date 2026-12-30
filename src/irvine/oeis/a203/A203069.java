package irvine.oeis.a203;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MexSequence;

/**
 * A203069 Lexicographically earliest sequence of distinct positive numbers such that a(n-1)+a(n) is odd and composite.
 * @author Gregory Morse
 */
public class A203069 extends Sequence1 {

  private final MexSequence mSeq = new MexSequence(1, (s, n) -> s.mex(k -> {
    final Z sum = s.previous().add(k);
    return sum.isOdd() && !sum.isProbablePrime();
  }), "1");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
