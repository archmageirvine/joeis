package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A257558 Triangle, read by rows, T(n,k) = k*Sum_{i=0..(n-k)/2} C(k,i)*C(2*n-k-4*i-1,n-2*i-k)/(n-2*i).
 * @author Gregory Morse
 */
public class A257558 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A257558() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(k)).multiply(Rationals.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(k), 2).floor().longValueExact(), i -> new Q(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k).subtract(Z.FOUR.multiply(i)).subtract(1), Z.valueOf(n).subtract(Z.TWO.multiply(i)).subtract(k))), Z.valueOf(n).subtract(Z.TWO.multiply(i))))).toZ());
  }
}
