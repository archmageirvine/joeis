package irvine.oeis.a001;

import irvine.oeis.gf.EgfSequence;

/**
 * A001862 Number of forests of least height with n nodes.
 * @author Sean A. Irvine
 */
public class A001862 extends EgfSequence {

  /** Construct the sequence. */
  public A001862() {
    super(0, "exp(x*(exp(x)-x/2))");
  }
}
