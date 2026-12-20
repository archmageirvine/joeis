package irvine.oeis.a126;

import irvine.oeis.gf.EgfSequence;

/**
 * A126673 Third diagonal of A126671.
 * @author Georg Fischer
 */
public class A126673 extends EgfSequence {

  /** Construct the sequence. */
  public A126673() {
    super(2, "(3*x^2-2*x-2*(1-x)^2*log(1-x))/(2*(1-x)^3)");
  }
}
