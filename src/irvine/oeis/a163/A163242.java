package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000695;
import irvine.oeis.a003.A003188;

/**
 * A163242 Row sums of A163233 and A163235.
 * @author Gregory Morse
 */
public class A163242 extends Sequence0 {

  private final A000695 mSpread = new A000695();
  private final A003188 mGray = new A003188();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    // Each coordinate occurs once in each bit position of the interleaving.
    mSum = mSum.add(mSpread.a(mGray.next()));
    return mSum.multiply(3);
  }
}
