package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A156540 Array A(n, k) = Product_{j=1..n} ( (k+1)^j - 1 ) with A(n, 0) = n!, read by antidiagonals.
 * @author Gregory Morse
 */
public class A156540 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A156540() {
    super(0, 0, 0, -1, (n, k) -> (Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Functions.FACTORIAL.z(n)) : new Q(1, Z.valueOf(k).pow(n)).multiply(Integers.SINGLETON.product(1, n, j -> Z.valueOf(k).add(1).pow(j).subtract(1)))).toZ());
  }
}
