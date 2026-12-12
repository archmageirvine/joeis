package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a402.A402832;

/**
 * A403098 Nonprime numbers k such that PrimePi(k) divides Sum_{d|k} PrimePi(d), where PrimePi = A000720.
 * @author Sean A. Irvine
 */
public class A403098 extends FilterSequence {

  /** Construct the sequence. */
  public A403098() {
    super(1, new A402832(), Predicates.COMPOSITE::is);
  }
}
