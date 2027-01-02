package irvine.oeis.a399;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001595;

/**
 * A399017 allocated for Muhammet Karag\u00f6z.
 * @author Sean A. Irvine
 */
public class A399017 extends FilterSequence {

  /** Construct the sequence. */
  public A399017() {
    super(1, new A001595().skip(), Predicates.SUM_OF_2_SQUARES::is);
  }
}
