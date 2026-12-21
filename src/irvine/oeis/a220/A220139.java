package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A220139 The highest value of the Collatz iteration (3x+1) starting at a(n-1) + 1, with a(1) = 1.
 * @author Gregory Morse
 */
public class A220139 extends Sequence1 {

  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    mA = mA.add(1);
    for (Z k = mA; !k.isOne(); k = Functions.COLLATZ.z(k)) {
      mA = mA.max(k);
    }
    return mA;
  }
}
