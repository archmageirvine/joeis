package irvine.oeis.a404;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005043;

/**
 * A404031 allocated for Ali Ashter.
 * @author Sean A. Irvine
 */
public class A404031 extends FilterSequence {

  /** Construct the sequence. */
  public A404031() {
    super(1, new A005043().skip(3), Predicates.TRIANGULAR::is);
  }
}
