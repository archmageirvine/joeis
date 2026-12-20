package irvine.oeis.a058;

import irvine.oeis.gf.EgfSequence;

/**
 * A058892 E.g.f.: exp(f(x)-1), where f(x) = o.g.f. for partitions (A000041), Product_{k&gt;=1} 1/(1-x^k).
 * @author Sean A. Irvine
 */
public class A058892 extends EgfSequence {

  /** Construct the sequence. */
  public A058892() {
    super(0, "exp(A000041(x)-1)");
  }
}
