package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MexSequence;

/**
 * A309668 a(n) is the least positive number of the form floor(2^k/n) for some k &gt;= 0 not yet in the sequence.
 * @author Gregory Morse
 */
public class A309668 extends Sequence1 {

  private final MexSequence mSeq = new MexSequence(1, (s, n) -> {
    Z power = Z.ONE.shiftLeft(s.mex().multiply(n).subtract(1).bitLength());
    while (s.contains(power.divide(n))) {
      power = power.multiply2();
    }
    return power.divide(n);
  }, "1");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
