package irvine.oeis.a022;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A022833 a(0)=2; thereafter a(n) = a(n-1) + prime(n) if a(n-1) &lt; prime(n), otherwise a(n) = a(n-1) - prime(n). Cf. A008348.
 * @author Sean A. Irvine
 */
public class A022833 extends PrependSequence {

  /** Construct the sequence. */
  public A022833() {
    super(new A022831(1, new A000040().skip(1), true), 2, 0);
  }
}
