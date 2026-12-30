package irvine.oeis.a358;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A358236 Number of factorizations of n where the sum of the factors is carryfree when the addition is done in the primorial base.
 * @author Gregory Morse
 */
public class A358236 extends Sequence1 {

  private long mN = 0;

  private Z count(final Z n, final Z min, final Z sum) {
    if (n.isOne()) {
      return Z.ONE;
    }
    Z total = PrimorialDigits.carryFree(sum, n) ? Z.ONE : Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.square().compareTo(n) > 0) {
        break;
      }
      if (d.compareTo(min) >= 0 && PrimorialDigits.carryFree(sum, d)) {
        total = total.add(count(n.divide(d), d, sum.add(d)));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    return count(Z.valueOf(++mN), Z.TWO, Z.ZERO);
  }
}
