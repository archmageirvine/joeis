package irvine.oeis.a361;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A361043 Array read by descending antidiagonals. A(n, k) is, if n &gt; 0, the number of multiset permutations of {0, 1} of length n * k where the number of occurrences of 1 are multiples of n. A(0, k) = k + 1.
 * @author Gregory Morse
 */
public class A361043 extends LambdaTriangle {

  /** Construct the sequence. */
  public A361043() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, n - k, j -> Binomial.binomial((long) (n - k) * k, j * k)));
  }
}
