package irvine.oeis.a051;

import irvine.oeis.gf.GfSequence;

/**
 * A051550 Numerators in expansion of 1/(10+sqrt(36+x)).
 * @author Sean A. Irvine
 */
public class A051550 extends GfSequence {

  /** Construct the sequence. */
  public A051550() {
    super(0, "1/(10+6*sqrt(1+x/36))");
  }
}
