package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178346 Triangle read by rows: T(n, k, m) = binomial(n, k) - m*binomial(n, k)*binomial(n+1, k)/(k+1) + m*A008292(n+1, k+1) with m = 3.
 * @author Gregory Morse
 */
public class A178346 extends LambdaTriangle {

  /** Construct the sequence. */
  public A178346() {
    super(0, (n, k) -> {
      final Z bin = Binomial.binomial(n, k);
      final Z narayana = bin.multiply(Binomial.binomial(n + 1, k)).divide(k + 1);
      return Functions.EULERIAN1.z(n + 1, k).subtract(narayana).multiply(3).add(bin);
    });
  }
}
