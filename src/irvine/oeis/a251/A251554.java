package irvine.oeis.a251;

import irvine.oeis.a098.A098550;

/**
 * A251554 a(1)=1, a(2)=2, a(3)=5; thereafter a(n) is the smallest number not occurring earlier having at least one common factor with a(n-2), but none with a(n-1).
 * @author Gregory Morse
 */
public class A251554 extends A098550 {

  /** Construct the sequence. */
  public A251554() {
    super(Rule.PENULTIMATE, 1, 2, 5);
  }
}
