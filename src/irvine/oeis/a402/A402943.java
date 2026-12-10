package irvine.oeis.a402;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a025.A025487;

/**
 * A402943 Cubefull numbers that are products of primorials.
 * @author Sean A. Irvine
 */
public class A402943 extends FilterSequence {

  /** Construct the sequence. */
  public A402943() {
    super(1, new A025487(), Predicates.CUBEFUL::is);
  }
}
