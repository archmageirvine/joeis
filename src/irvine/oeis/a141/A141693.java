package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141693 Triangle read by rows: T(n,k) = (2*k - n)*A008292(n,k) with T(n,n) = n, 0 &lt;= k &lt;= n, where A008292 is the triangle of Eulerian numbers.
 * @author Gregory Morse
 */
public class A141693 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141693() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).equals(Z.valueOf(k)) ? Z.valueOf(n) : Z.TWO.multiply(k).subtract(n)
        .multiply(Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(j).multiply(Z.valueOf(k).subtract(j)
        .add(1).pow(n)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))))));
  }
}
