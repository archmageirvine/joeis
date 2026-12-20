package irvine.oeis.a022;

import irvine.oeis.a008.A008578;

/**
 * A022837 a(n) = c(0)*p(0) + ... + c(n)*p(n), where c(i) = 1 if a(i-1) &lt; p(i) and c(i) = -1 if a(i-1) &gt;= p(i) (p(0) = 1, p(i) = prime(i)).
 * @author Sean A. Irvine
 */
public class A022837 extends A022831 {

  /** Construct the sequence. */
  public A022837() {
    super(0, new A008578(), false);
  }
}
