package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MexSequence;

/**
 * A101544 Smallest permutation of the natural numbers with a(3*k-2) + a(3*k-1) = a(3*k), k &gt; 0.
 * @author Gregory Morse
 */
public class A101544 extends Sequence1 {

  private final MexSequence mSeq = new MexSequence(1, (s, n) -> {
    if (n % 3 == 0) {
      return s.previous().add(s.a(n - 2));
    }
    return n % 3 == 1 ? s.mex() : s.mex(k -> !s.contains(s.previous().add(k)));
  }, "1");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
