package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A258566 Triangle in which n-th row contains all possible products of n-1 of the first n primes in descending order.
 * @author Gregory Morse
 */
public class A258566 extends LambdaTriangle {

  /** Construct the sequence. */
  public A258566() {
    super(1, 1, 1, (n, k) -> Functions.PRIMORIAL_COUNT.z(n).divide(Functions.PRIME.z(k)));
  }
}
