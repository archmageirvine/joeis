package irvine.oeis.a277;

import irvine.oeis.triangle.LambdaArray;

/**
 * A277320 Square array A(n,k) = A048720(A065621(n), k), read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A277320 extends LambdaArray {

  /** Construct the sequence. */
  public A277320() {
    super(1, 1, 1, -1, (n, k) -> A277199.product(k, n));
  }
}
