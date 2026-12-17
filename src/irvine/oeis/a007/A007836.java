package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007836 Springer numbers associated with symplectic group.
 * @author Sean A. Irvine
 */
public class A007836 extends EgfSequence {

  /** Construct the sequence. */
  public A007836() {
    super(0, "(2*cos(x)-1)/(cos(x)-sin(x))");
  }
}
