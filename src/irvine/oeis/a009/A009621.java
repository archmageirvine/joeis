package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009621 Expansion of sinh(x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009621 extends EgfSequence {

  /** Construct the sequence. */
  public A009621() {
    super(0, "cosh(log(1+x))*sinh(x)");
  }
}
