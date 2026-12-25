package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141696 Triangle read by rows, T(n, k) = ( ( 6 * Sum_{j=0..k+1} (-1)^j * binomial(n+1, j) * (k-j+1)^n ) - 4 * binomial(n-1, k) ) / 2.
 * @author Gregory Morse
 */
public class A141696 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141696() {
    super(1, 1, 0, (n, k) -> Functions.EULERIAN1.z(n, k).multiply(3).subtract(Binomial.binomial(n - 1, k).multiply2()));
  }
}
