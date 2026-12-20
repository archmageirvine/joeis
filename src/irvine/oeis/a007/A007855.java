package irvine.oeis.a007;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007855 Infima closed sets in rooted plane trees on n nodes.
 * @author Sean A. Irvine
 */
public class A007855 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A007855() {
    super(1, "(1+sqrt(1-4*x))*(1-sqrt(3-2/sqrt(1-4*x)))/4");
  }
}
