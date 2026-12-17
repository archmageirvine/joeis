package irvine.oeis.a259;

import irvine.oeis.gf.EgfSequence;

/**
 * A259533 Number of restricted barred preferential arrangements of an n-set having 3 bars in which 3 fixed sections are restricted sections and 1 section is a free section.
 *
 * E.g.f.: exp(3*x)/(2-exp(x))
 * @author Georg Fischer
 */
public class A259533 extends EgfSequence {

  /** Construct the sequence. */
  public A259533() {
    super(0, "exp((3*x))/(2-exp(x))");
  }
}
