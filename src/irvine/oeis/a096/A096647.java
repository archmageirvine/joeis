package irvine.oeis.a096;

import irvine.oeis.gf.EgfSequence;

/**
 * A096647 Number of partitions of an n-set with even number of even blocks.
 *
 * E.g.f.: exp(sinh(x))*cosh(cosh(x)-1)
 * @author Georg Fischer
 */
public class A096647 extends EgfSequence {

  /** Construct the sequence. */
  public A096647() {
    super(0, "exp(sinh(x))*cosh((cosh(x)-1))");
  }
}
