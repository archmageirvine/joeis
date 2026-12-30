package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143836 Triangle read by rows: T(r,c) = (prime(r+2) + prime(c+1))/2.
 * @author Gregory Morse
 */
public class A143836 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143836() {
    super(1, 1, 1, (n, k) -> Functions.PRIME.z(n + 2).add(Functions.PRIME.z(k + 1)).divide2());
  }
}
