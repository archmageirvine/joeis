package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A247582 Triangle, read by rows, T(n,k) = (k+1)*Sum_{i=0..n-k} C(k+2*i,i)*C(n-i-1,n-k-i)/(k+i+1).
 * @author Gregory Morse
 */
public class A247582 extends LambdaTriangle {

  /** Construct the sequence. */
  public A247582() {
    super(0, (n, k) -> k == 0 ? Functions.CATALAN.z(n) : Integers.SINGLETON.sum(0, n - k, i ->
      Binomial.binomial(k + 2 * i, i).multiply(k + 1).divide(k + i + 1).multiply(Binomial.binomial(n - i - 1, k - 1))));
  }
}
