package irvine.oeis.a264;

import irvine.oeis.a246.A246946;

/**
 * A264664 a(1)=210; for n &gt; 1, a(n) is the least integer not occurring earlier such that a(n) shares exactly four distinct prime divisors with a(n-1).
 * @author Gregory Morse
 */
public class A264664 extends A246946 {

  /** Construct the sequence. */
  public A264664() {
    super(4, 210);
  }
}
