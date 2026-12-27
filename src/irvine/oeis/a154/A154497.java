package irvine.oeis.a154;

import irvine.oeis.a062.A062391;

/**
 * A154497 a(n) is the least prime &gt; a(n-1) such that a(n-2) + a(n-1) + a(n) is prime, with a(1)=3, a(2)=11.
 * @author Gregory Morse
 */
public class A154497 extends A062391 {

  /** Construct the sequence. */
  public A154497() {
    super(3, 11);
  }
}
