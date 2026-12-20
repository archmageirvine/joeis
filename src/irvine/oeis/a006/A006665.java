package irvine.oeis.a006;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A006665 G.f.: { ( Product_{j=1..infinity} (1-x^j) - 1 )/x }^24.
 * @author Sean A. Irvine
 */
public class A006665 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A006665() {
    super(0, "((A010815(x)-1)/x)^24");
  }
}
