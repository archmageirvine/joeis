package irvine.oeis.a145;

import irvine.oeis.QuotientSequence;

/**
 * A145277 a(n) = A145234(n+1)/A145234(n).
 * @author Georg Fischer
 */
public class A145277 extends QuotientSequence {

  /** Construct the sequence. */
  public A145277() {
    super(new A145234(), new A145234(), 2, 1);
  }
}
