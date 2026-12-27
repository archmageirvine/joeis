package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a050.A050602;

/**
 * A372554 a(n) = A050602(n, 2n+1).
 * @author Gregory Morse
 */
public class A372554 extends Sequence0 {

  private final A050602 mArray = new A050602();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(mArray.get(mN, 2 * mN + 1));
  }
}
