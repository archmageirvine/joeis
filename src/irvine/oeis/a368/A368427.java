package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.a053.A053644;
import irvine.oeis.a367.A367562;

/**
 * A368427 A permutation related to the Christmas tree pattern map (A367508): a(1) = 1, and for any n &gt; 1, a(n) = A053644(n) + A367562(n-1).
 * @author Gregory Morse
 */
public class A368427 extends A367562 {

  private final A053644 mBit = new A053644();
  private int mN = 0;

  @Override
  public Z next() {
    return ++mN == 1 ? Z.ONE : mBit.a(mN).add(super.next());
  }
}
