package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A259691 Triangle read by rows: T(n,k) number of arrangements of non-attacking rooks on an n X n right triangular board where the top rook is in row k (n &gt;= 0, 1 &lt;= k &lt;= n+1).
 * @author Gregory Morse
 */
public class A259691 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A259691() {
    super(0, 0, 1, (n, k) ->
      (Z.valueOf(k).compareTo(Z.valueOf(n)) > 0) ? Z.ONE : Integers.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).longValueExact(), i -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(i))
        .multiply(Z.valueOf(k).pow(i)).multiply(Functions.BELL.z(Z.valueOf(n).subtract(k).subtract(i))))
        .multiply(k));
  }
}
