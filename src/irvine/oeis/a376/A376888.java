package irvine.oeis.a376;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.MultiplicativeSequence;

/**
 * A376888
 * @author Gregory Morse
 */
public class A376888 extends MultiplicativeSequence {

  private static Z factor(final Z p, final int e) {
    final List<Z> digits = ZUtils.factorialBaseList(Z.valueOf(e));
    int k = digits.size();
    Z prod = Z.ONE;
    for (final Z d : digits) {
      if (!d.isZero()) {
        final Z q = p.pow(Functions.FACTORIAL.l(k));
        prod = prod.multiply(q.pow(d.longValueExact() + 1).subtract(1).divide(q.subtract(1)));
      }
      --k;
    }
    return prod;
  }

  /** Construct the sequence. */
  public A376888() {
    super(1, A376888::factor);
  }
}
