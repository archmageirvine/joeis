package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A108267 Triangle read by rows, T(n, k) = [x^k] (1-x)^(n+1)*Sum_{j=0..n} binomial(n + n*j + j, n*j + j)*x^j.
 * @author Gregory Morse
 */
public class A108267 extends LambdaTriangle {

  /** Construct the sequence. */
  public A108267() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(n + 1, k - j)
      .multiply(Functions.BINOMIAL.z(n + (n + 1L) * j, n)).multiply(((k - j) & 1) == 0 ? 1 : -1)));
  }
}
