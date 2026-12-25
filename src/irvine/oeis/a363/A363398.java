package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A363398 Triangle read by rows. T(n, k) = [x^k] P(n, x), where P(n, x) = Sum_{k=0..n} 2^(n - k) * Sum_{j=0..k} (x^j * binomial(k, j) * (2*j + 1)^n), (secant case).
 * @author Gregory Morse
 */
public class A363398 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A363398() {
    super(0, 0, 0, (n, k) -> Z.TWO.multiply(k).add(1).pow(n).multiply(Z.TWO.pow(Z.valueOf(n).add(1)).subtract(Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))))));
  }
}
