package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009047 Expansion of cos(sin(x)*cosh(x)), even terms only.
 * @author Sean A. Irvine
 */
public class A009047 extends EgfSequence {

  /** Construct the sequence. */
  public A009047() {
    super(0, 2, "cos((sin(x)*cosh(x)))");
  }
}
