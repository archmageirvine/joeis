package irvine.oeis.a145;

import irvine.oeis.QuotientSequence;

/**
 * A145275 a(n) = A145232(n+1)/A145232(n).
 * @author Georg Fischer
 */
public class A145275 extends QuotientSequence {

  /** Construct the sequence. */
  public A145275() {
    super(new A145232(), new A145232(), 2, 1);
  }
}
