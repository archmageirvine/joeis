package irvine.oeis.a400;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a023.A023197;

/**
 * A400090 allocated for Guido Avagliano.
 * @author Sean A. Irvine
 */
public class A400090 extends FilterSequence {

  /** Construct the sequence. */
  public A400090() {
    super(1, new A023197(), k -> !Predicates.PRACTICAL.is(k));
  }
}
