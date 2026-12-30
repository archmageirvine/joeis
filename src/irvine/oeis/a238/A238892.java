package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a110.A110493;

/**
 * A238892 Index of last squarefree number in the first half of row n of Pascal's triangle.
 * @author Gregory Morse
 */
public class A238892 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    int k = ++mN / 2;
    while (A110493.squareDivisor(mN, k, false) != 0) {
      --k;
    }
    return Z.valueOf(k);
  }
}
