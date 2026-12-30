package irvine.oeis.a306;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A306405 T(n,k) = k*Sum_{i=0..(n-k)/2} C(k,2*k+2*i-n)*C(k+2*i-1,i)/(k+i), triangle read by rows for n &gt;= 1 and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A306405 extends LambdaTriangle {

  /** Construct the sequence. */
  public A306405() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(0, (n - k) / 2, i -> Binomial.binomial(k, n - k - 2 * i)
      .multiply(Binomial.binomial(k + 2 * i - 1, i)).multiply(k).divide(k + i)));
  }
}
