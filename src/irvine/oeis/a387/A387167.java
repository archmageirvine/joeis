package irvine.oeis.a387;

import irvine.math.z.Z;

/**
 * A387167 Numbers k for which gcd(k, A003961(k)) = gcd(sigma(k), A003961(k)) = 1, and that satisfy Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A387167 extends A387164 {

  /** Construct the sequence. */
  public A387167() {
    super(Z::isOne);
  }
}
