package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A156576 Square array T(n, k) = Product_{j=1..n} ( Sum_{i=0..j-1} (i+1)*(k+1)^i ) with T(n, 0) = n!, read by antidiagonals.
 * @author Gregory Morse
 */
public class A156576 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A156576() {
    super(0, 0, 0, -1, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Functions.FACTORIAL.z(n)) : new Q(Integers.SINGLETON.product(1, n, j -> Z.valueOf(1).subtract(Z.valueOf(j).add(1).multiply(Z.valueOf(k).add(1).pow(j))).add(Z.valueOf(k).add(1).pow(Z.valueOf(j).add(1)).multiply(j))), Z.valueOf(k).pow(Z.valueOf(2).multiply(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
