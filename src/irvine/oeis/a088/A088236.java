package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A088236 Total number of digits (in base 2) in all preceding terms in the sequence.
 * @author Gregory Morse
 */
public class A088236 extends Sequence0 {

  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    final Z res = mA;
    mA = mA.add(Math.max(1, mA.bitLength()));
    return res;
  }
}
