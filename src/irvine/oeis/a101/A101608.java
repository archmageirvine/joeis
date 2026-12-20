package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A101608 Solution to Tower of Hanoi puzzle encoded in pairs with the moves (1,2),(2,3),(3,1),(2,1),(3,2),(1,3). The disks are moved from peg 1 to 2. For a tower of k disks use the first 2^k-1 number pairs.
 * @author Sean A. Irvine
 */
public class A101608 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    Z k = n;
    boolean swap = false;
    while (k.testBit(0) == k.testBit(1)) {
      swap = !swap;
      k = k.divide2();
    }
    final long peg = (k.shiftRight(2).mod(3) + (k.isEven() ? 1 : 0)) % 3 + 1;
    return Z.valueOf(swap && peg != 1 ? 5 - peg : peg);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
