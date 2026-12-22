package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173706 Triangle read by rows, of p*(q-1) for primes p, q with p&gt;q.
 * @author Gregory Morse
 */
public class A173706 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173706() {
    super(1, 2, 1, (n, k) -> Functions.PRIME.z(n).multiply(Functions.PRIME.z(k).subtract(1)));
  }
}
