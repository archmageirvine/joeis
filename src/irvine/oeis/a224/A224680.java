package irvine.oeis.a224;

import irvine.math.predicate.Predicates;

/**
 * A224680 a(n) = A224678(n^2).
 * @author Gregory Morse
 */
public class A224680 extends A224607 {

  /** Construct the sequence. */
  public A224680() {
    super(Predicates.TRIANGULAR::is);
  }
}
