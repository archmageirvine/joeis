package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A331436 Array read by antidiagonals: A(n,k) is the number of n element multisets of n element multisets of a k-set.
 * @author Gregory Morse
 */
public class A331436 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A331436() {
    super(0, 0, 0, -1, (n, k) -> Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1), Z.valueOf(n)).add(n).subtract(1), Z.valueOf(n)));
  }
}
