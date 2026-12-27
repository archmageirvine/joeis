package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.oeis.a019.A019532;

/**
 * A271168 Numbers n such that Fibonacci(n) divides p! where p is n-th prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A271168 extends A019532 {

  /** Construct the sequence. */
  public A271168() {
    super(18, k -> Functions.FACTORIAL.z(Functions.PRIME.l(k)));
  }
}
