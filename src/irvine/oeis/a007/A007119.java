package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007119 Expansion of (1-x)^sin(x).
 * @author Sean A. Irvine
 */
public class A007119 extends EgfSequence {

  /** Construct the sequence. */
  public A007119() {
    super(0, "exp((sin(x)*log(1+(-x))))");
  }
}
