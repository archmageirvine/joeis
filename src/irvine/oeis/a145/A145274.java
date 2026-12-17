package irvine.oeis.a145;

import irvine.oeis.QuotientSequence;

/**
 * A145274 a(n) = A145231(n+1)/A145231(n).
 * @author Georg Fischer
 */
public class A145274 extends QuotientSequence {

  /** Construct the sequence. */
  public A145274() {
    super(new A145231(), new A145231(), 2, 1);
  }
}
