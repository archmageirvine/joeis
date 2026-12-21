package irvine.oeis.a142;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A142070 Triangle T(n,k) read by rows: the coefficient [x^k] of the polynomial Product_{i=1..n} (i+1)*x-i in row n&gt;=0 and column 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A142070 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A142070() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(j)
        .add(n).subtract(k), Z.valueOf(n).subtract(k))).multiply(Functions.STIRLING1.z(Z.valueOf(n)
        .add(1), Z.valueOf(k).subtract(j).add(1)))));
  }
}
