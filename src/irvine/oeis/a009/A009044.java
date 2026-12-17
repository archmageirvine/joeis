package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009044 Expansion of cos(sin(x))/cosh(x), even terms only.
 * @author Sean A. Irvine
 */
public class A009044 extends EgfSequence {

  /** Construct the sequence. */
  public A009044() {
    super(0, 2, "cos(sin(x))/cosh(x)");
  }
}
