package irvine.oeis.a145;

import irvine.oeis.QuotientSequence;

/**
 * A145276 a(n) = A145233(n+1)/A145233(n).
 * @author Georg Fischer
 */
public class A145276 extends QuotientSequence {

  /** Construct the sequence. */
  public A145276() {
    super(new A145233(), new A145233(), 2, 1);
  }
}
