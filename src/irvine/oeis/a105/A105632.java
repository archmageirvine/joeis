package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A105632 Triangle, read by rows, where the g.f. A(x,y) satisfies the equation: A(x,y) = 1/(1-x*y) + x*A(x,y) + x^2*A(x,y)^2.
 * x^2*A(x,y)^2.
 * @author Gregory Morse
 */
public class A105632 extends LambdaTriangle {

  /** Construct the sequence. */
  public A105632() {
    super(0, A105632::entry);
  }

  static Z entry(final long n, final long k) {
    return n < k ? Z.ZERO : Integers.SINGLETON.sum(0, (n - k) / 2,
      j -> Functions.CATALAN.z(j).multiply(Binomial.binomial(j + k, k)).multiply(Binomial.binomial(n - k, 2 * j)));
  }
}
