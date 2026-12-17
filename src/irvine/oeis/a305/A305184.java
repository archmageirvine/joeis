package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001220;

/**
 * A305184 Multiplicative order of 2 (mod p^2), where p is the n-th Wieferich prime (A001220).
 * @author Georg Fischer
 */
public class A305184 extends Sequence1 {

  private final A001220 mPrimes = new A001220();

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    return Functions.ORDER.z(p.square(), Z.TWO);
  }
}
