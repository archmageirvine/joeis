package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A116924 Triangle T(n,k) = B(k,n) - B(k-1,n) where B(n,m) = Sum_{i=0..n} binomial(m,i) (3*i+1).
 * @author Gregory Morse
 */
public class A116924 extends LambdaTriangle {

  /** Construct the sequence. */
  public A116924() {
    super(0, (n, k) -> Functions.BINOMIAL.z(n, k).multiply(3L * k + 1));
  }
}
