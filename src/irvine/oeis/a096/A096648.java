package irvine.oeis.a096;

import irvine.oeis.gf.EgfSequence;

/**
 * A096648 Number of partitions of an n-set with odd number of even blocks.
 *
 * E.g.f.: exp(sinh(x))*sinh(cosh(x)-1)
 * @author Georg Fischer
 */
public class A096648 extends EgfSequence {

  /** Construct the sequence. */
  public A096648() {
    super(1, "exp(sinh(x))*sinh((cosh(x)-1))");
  }
}
