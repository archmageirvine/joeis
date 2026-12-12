package irvine.oeis.a227;

import irvine.oeis.a006.A006318;
import irvine.oeis.a006.A006319;
import irvine.oeis.a006.A006603;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A227505 Schroeder triangle sums: a(n) = A006603(n+3) - A006318(n+3) - A006319(n+2).
 * @author Gregory Morse
 */
public class A227505 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A227505() {
    super(1, (n, s) -> s[2].a(n + 3).subtract(s[0].a(n + 3)).subtract(s[1].a(n + 2)),
      source(0, new A006318()), source(0, new A006319()), source(0, new A006603()));
  }
}
