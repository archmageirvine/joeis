package irvine.oeis.a402;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a369.A369361;

/**
 * A402945 Cubefull numbers that are not products of primorials.
 * @author Sean A. Irvine
 */
public class A402945 extends FilterSequence {

  /** Construct the sequence. */
  public A402945() {
    super(1, new A369361(), Predicates.CUBEFUL::is);
  }
}
