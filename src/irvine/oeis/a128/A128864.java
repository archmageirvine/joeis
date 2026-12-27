package irvine.oeis.a128;

import irvine.oeis.a116.A116204;

/**
 * A128864 a(0)=a(1)=1. For n&gt;=2, a(n) = number of positive divisors of n that are coprime to (a(n-1) + a(n-2)).
 * @author Gregory Morse
 */
public class A128864 extends A116204 {

  /** Construct the sequence. */
  public A128864() {
    super(true);
  }
}
