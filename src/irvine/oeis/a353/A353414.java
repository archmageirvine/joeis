package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A353414 Number of ways to write n as a product of the terms of A353355 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353414 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A353414() {
    // Divisor classes 1 and -1 pair by complementation when the total
    // weight is zero mod 3. An exponent 2 mod 3 makes all classes equal.
    // Otherwise the divisor count is not divisible by 3, so the two
    // classes paired by complementation are the only equal pair.
    super(d -> Jaguar.factor(d).sigma0().mod(3) == 0 || A353353.balance(d) % 3 == 0, false);
  }
}
