package irvine.oeis.a251;

import irvine.oeis.a098.A098550;

/**
 * A251604 A Zumkeller-type sequence (cf. A098550): a(n) = n if n &lt;= 3, otherwise the smallest number not occurring earlier having at least one common factor with a(n-2)+a(n-1), but none with a(n-1).
 * occurring earlier having at least one common factor with a(n-2)+a(n-1), but none with a(n-1).
 * @author Gregory Morse
 */
public class A251604 extends A098550 {

  /** Construct the sequence. */
  public A251604() {
    super(Rule.SUM, 1, 2, 3);
  }
}
