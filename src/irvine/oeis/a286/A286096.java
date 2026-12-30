package irvine.oeis.a286;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A286096 Triangle read by rows giving numerators of the Fourier expansion of cos^n(x).
 * @author Gregory Morse
 */
public class A286096 extends LambdaTriangle {

  /** Construct the sequence. */
  public A286096() {
    super(0, (n, k) -> {
      if (((n - k) & 1) != 0) {
        return Z.ZERO;
      }
      final Z b = Binomial.binomial(n, (n - k) / 2);
      return k == 0 && n > 0 ? b.divide2() : b;
    });
  }
}
