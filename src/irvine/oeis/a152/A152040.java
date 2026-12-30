package irvine.oeis.a152;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A152040 Decimal expansion of an "almost" BBP type solution in base 20: a=Sum[(1/20^n)*(4/(10*n + 1) + (-2)/(10*n + 2) + (-3)/(10*n + 7) + 5/(10*n + 9)), {n, 0, Infinity}].
 * @author Gregory Morse
 */
public class A152040 extends RapidRationalSum {

  /** Construct the sequence. */
  public A152040() {
    super(1, 0, 0, k -> new Q(4, 10L * k + 1).subtract(new Q(2, 10L * k + 2))
      .subtract(new Q(3, 10L * k + 7)).add(new Q(5, 10L * k + 9)).divide(Z.valueOf(20).pow(k)));
  }
}
