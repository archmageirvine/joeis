package irvine.oeis.a208;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a053.A053696;

/**
 * A208242 Perfect powers y^q with y &gt; 1 and q &gt; 1 which are Brazilian repunits with three or more digits in some base.
 * @author Georg Fischer
 */
public class A208242 extends FilterSequence {

  /** Construct the sequence. */
  public A208242() {
    super(1, new A053696(), Predicates.POWER::is);
  }
}
