package irvine.oeis.a078;

import irvine.oeis.gf.EgfSequence;

/**
 * A078944 First column of A078939, the fourth power of lower triangular matrix A056857.
 *
 * E.g.f.: exp(4*(exp(x)-1))
 * @author Georg Fischer
 */
public class A078944 extends EgfSequence {

  /** Construct the sequence. */
  public A078944() {
    super(0, "exp((4*(exp(x)-1)))");
  }
}
