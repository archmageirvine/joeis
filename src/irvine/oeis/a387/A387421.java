package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A387421 Numbers k such that sigma(k) &gt;= 2*A057521(k), where A057521(n) gives the powerful part of n, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A387421 extends ComplementSequence {

  /** Construct the sequence. */
  public A387421() {
    super(1, Z.ONE, new A387420());
  }
}
