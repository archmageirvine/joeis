package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.oeis.base.RightTruncatableNumbers;

/**
 * A238850 Right-truncatable reversible primes in base 10.
 * @author Georg Fischer
 */
public class A238850 extends RightTruncatableNumbers {

  /** Construct the sequence. */
  public A238850() {
    super(10, n -> n.isPrime() && Functions.REVERSE.z(10, n).isPrime());
  }
}
