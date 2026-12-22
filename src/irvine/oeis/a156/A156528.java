package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156528 Triangle read by rows: T(n,m) = (-1)^n*Sum_{i=0..m} (-1)^(m-i)*binomial(n-i-1, m-i)*Stirling_1(n+i+1,i+1), for 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A156528 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156528() {
    super(0, 0, 0, (n, k) ->
      Z.NEG_ONE.pow(n).multiply(Integers.SINGLETON.sum(0, k, i -> Z.NEG_ONE.pow(Z.valueOf(k).subtract(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).subtract(1), Z.valueOf(k).subtract(i)))
        .multiply(Functions.STIRLING1.z(Z.valueOf(n).add(i).add(1), Z.valueOf(i).add(1))))));
  }
}
