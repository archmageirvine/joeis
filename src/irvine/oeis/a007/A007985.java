package irvine.oeis.a007;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007985 Co-growth function of the group &lt; a, b, a^{-1}, b^{-1} | b &gt;, isomorphic to Z (counting only reduced words).
 * @author Sean A. Irvine
 */
public class A007985 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A007985() {
    super(1, "(1+x)*sqrt(1-x)/sqrt(1-3*x+3*x^2-9*x^3)");
  }
}
