package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A286625 Square array A(n,k) = A276945(n,k)/A002110(k-1), read by descending antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A286625 extends A286615 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (mK < 0) {
      mK = mN++;
    }
    return super.next().add(1).divide(Functions.PRIMORIAL_COUNT.z(mK--));
  }
}
