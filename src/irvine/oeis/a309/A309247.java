package irvine.oeis.a309;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A309247 a(n) = Sum_{k=0..n} (p(n,k) mod 2), where p(n,k) = number of partitions of n into k parts.
 * @author Gregory Morse
 */
public class A309247 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : Integers.SINGLETON.sum(1, mN, k -> mPartitions.a(mN, k).isOdd() ? Z.ONE : Z.ZERO);
  }
}
