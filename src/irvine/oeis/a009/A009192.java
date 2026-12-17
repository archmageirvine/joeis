package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009192 E.g.f. exp(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009192 extends EgfSequence {

  /** Construct the sequence. */
  public A009192() {
    super(0, "exp((log(1+x)*cos(x)))");
  }
}
