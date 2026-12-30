package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MexSequence;

/**
 * A210770 a(1) = 1, a(2) = 2; for n &gt; 1, a(2*n+2) = smallest number not yet seen, a(2*n+1) = a(2*n) + a(2*n+2).
 * @author Gregory Morse
 */
public class A210770 extends Sequence1 {

  private final MexSequence mSeq = new MexSequence(1, (s, n) -> (n & 1) == 0 ? s.mex() : s.previous().add(s.mex()), "1, 2");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
