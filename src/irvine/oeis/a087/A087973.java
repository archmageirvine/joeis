package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087973 Maximal term in Collatz-iteration started at 3^n.
 * @author Gregory Morse
 */
public class A087973 extends Sequence1 {

  private Z mPower = Z.ONE;

  @Override
  public Z next() {
    mPower = mPower.multiply(3);
    Z max = mPower;
    for (Z k = mPower; !k.isOne(); k = Functions.COLLATZ.z(k)) {
      max = max.max(k);
    }
    return max;
  }
}
