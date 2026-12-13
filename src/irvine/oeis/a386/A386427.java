package irvine.oeis.a386;

import irvine.oeis.EulerSquareFormSequence;

/**
 * A386427 Odd nondeficient numbers of the form p^(1+4k) * r^2, where p is prime of the form 1+4m, r &gt; 1, and gcd(p,r) = 1.
 * @author Gregory Morse
 */
public class A386427 extends EulerSquareFormSequence {

  /** Construct the sequence. */
  public A386427() {
    super(0, true);
  }
}
