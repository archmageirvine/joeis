package irvine.oeis.a297;

import irvine.oeis.a006.A006129;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A297007 Number of edge covers in the n-barbell graph.
 * @author Gregory Morse
 */
public class A297007 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A297007() {
    super(1, (n, s) -> s[0].a(n).square().add(s[0].a(n).add(s[0].a(n - 1)).square()),
      source(0, new A006129()));
  }
}
