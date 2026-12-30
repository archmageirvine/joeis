package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A256640 Triangle read by rows: T(n,k) =  Sum_{i=n-k..n} C(k-1,n-i)*C(i,n-k)*C(2*i,i)/(i+1).
 * @author Gregory Morse
 */
public class A256640 extends LambdaTriangle {

  /** Construct the sequence. */
  public A256640() {
    super(0, (n, k) -> k == 0 ? Functions.CATALAN.z(n) : Integers.SINGLETON.sum(n - k, n, i ->
      Binomial.binomial(k - 1, n - i).multiply(Binomial.binomial(i, n - k)).multiply(Functions.CATALAN.z(i))));
  }
}
