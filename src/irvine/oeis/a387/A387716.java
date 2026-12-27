package irvine.oeis.a387;

import irvine.oeis.a378.A378664;

/**
 * A387716 Greatest divisor d of n such that sigma(d) &lt; 2*d &lt; A003961(d), or 1 if no such divisor exists, where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A387716 extends A378664 {

  /** Construct the sequence. */
  public A387716() {
    super(true);
  }
}
