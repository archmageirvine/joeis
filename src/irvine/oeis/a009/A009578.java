package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009578 E.g.f. sinh(log(1+x))/exp(x). Unsigned sequence gives degrees of (finite by nilpotent) representations of Braid groups.
 * @author Sean A. Irvine
 */
public class A009578 extends EgfSequence {

  /** Construct the sequence. */
  public A009578() {
    super(0, "sinh(log(1+x))/exp(x)");
  }
}
