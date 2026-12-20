package irvine.oeis.a000;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000269 Number of trees with n nodes, 3 of which are labeled.
 * @author Sean A. Irvine
 */
public class A000269 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000269() {
    super(3, "A000081(x)^3*(3-2*A000081(x))/(1-A000081(x))^3");
  }
}
