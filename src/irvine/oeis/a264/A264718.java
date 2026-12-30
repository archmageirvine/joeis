package irvine.oeis.a264;

import irvine.oeis.a246.A246946;

/**
 * A264718 a(1)=2310; for n &gt; 1, a(n) is the least integer not occurring earlier such that a(n) shares exactly five distinct prime divisors with a(n-1).
 * @author Gregory Morse
 */
public class A264718 extends A246946 {

  /** Construct the sequence. */
  public A264718() {
    super(5, 2310);
  }
}
