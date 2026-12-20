package irvine.oeis.a164;

import irvine.math.function.Functions;

/**
 * A164324 Numbers k such that k = prime(P) + pi(P), where P is product of digits of k.
 * @author Gregory Morse
 */
public class A164324 extends A164322 {

  /** Construct the sequence. */
  public A164324() {
    super(Functions.PRIME_PI);
  }
}
