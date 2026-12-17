package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009046 Expansion of cos(sin(x)*cos(x)), even terms only.
 * @author Sean A. Irvine
 */
public class A009046 extends EgfSequence {

  /** Construct the sequence. */
  public A009046() {
    super(0, 2, "cos((sin(x)*cos(x)))");
  }
}
