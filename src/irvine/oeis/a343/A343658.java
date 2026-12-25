package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A343658 Array read by antidiagonals where A(n,k) is the number of ways to choose a multiset of k divisors of n.
 * @author Gregory Morse
 */
public class A343658 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A343658() {
    super(1, 1, 0, -1, (n, k) -> Functions.BINOMIAL.z(Functions.SIGMA0.z(n).add(k).subtract(1), Z.valueOf(k)));
  }
}
