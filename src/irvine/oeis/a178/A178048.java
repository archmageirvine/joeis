package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178048 Triangle T(n, m) = ( |-A008292(n+1,m+1)^2 + 2*binomial(n, m)^2| + A008292(n+1,m+1)*binomial(n, m) )/2 read by rows.
 * @author Gregory Morse
 */
public class A178048 extends LambdaTriangle {

  /** Construct the sequence. */
  public A178048() {
    super(0, (n, k) -> {
      final Z bin = Binomial.binomial(n, k);
      final Z e = Functions.EULERIAN1.z(n + 1, k);
      return bin.square().multiply2().subtract(e.square()).abs().add(e.multiply(bin)).divide2();
    });
  }
}
