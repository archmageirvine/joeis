package irvine.oeis.a365;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A365196 a(n) is the least k such that 2^k + n is not squarefree.
 * @author Gregory Morse
 */
public class A365196 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z power = Z.ONE;
    while (Predicates.SQUARE_FREE.is(power.add(mN))) {
      power = power.multiply2();
    }
    return Z.valueOf(power.bitLength() - 1);
  }
}
