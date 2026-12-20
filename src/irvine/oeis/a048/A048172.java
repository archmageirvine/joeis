package irvine.oeis.a048;

import irvine.oeis.gf.EgfSequence;

/**
 * A048172 Number of labeled series-parallel graphs with n edges.
 * @author Sean A. Irvine
 */
public class A048172 extends EgfSequence {

  /** Construct the sequence. */
  public A048172() {
    super(1, "reversion(log(1+x)-x^2/(1+x))");
  }
}
