package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277011 Left inverse of A277012.
 * @author Gregory Morse
 */
public class A277011 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    Z fact = Z.ONE;
    int k = 1;
    for (long v = ++mN; v != 0; v >>>= 1) {
      if ((v & 1) == 1) {
        sum = sum.add(fact);
      } else {
        fact = fact.multiply(++k);
      }
    }
    return sum;
  }
}
