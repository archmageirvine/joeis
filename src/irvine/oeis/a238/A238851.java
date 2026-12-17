package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.oeis.base.RightTruncatableNumbers;

/**
 * A238851 Right-truncatable, reversible primes in base 16.
 * @author Georg Fischer
 */
public class A238851 extends RightTruncatableNumbers {

  /** Construct the sequence. */
  public A238851() {
    super(16, n -> n.isPrime() && Functions.REVERSE.z(16, n).isPrime());
  }
}
