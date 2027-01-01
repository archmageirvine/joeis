package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A336685 Sum of 2^k for residue k in among Lucas numbers mod n.
 * @author Gregory Morse
 */
public class A336685 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long a = 2 % mN;
    long b = 1 % mN;
    Z res = Z.ZERO;
    do {
      res = res.setBit(Math.toIntExact(a));
      final long t = (a + b) % mN;
      a = b;
      b = t;
    } while (a != 2 % mN || b != 1 % mN);
    return res;
  }
}
