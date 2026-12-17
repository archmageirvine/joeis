package irvine.oeis.a025;

import irvine.oeis.gf.EgfSequence;

/**
 * A025167 E.g.f: exp(x/(1-2*x))/(1-2*x).
 * @author Sean A. Irvine
 */
public class A025167 extends EgfSequence {

  /** Construct the sequence. */
  public A025167() {
    super(0, "exp(x/(1-2*x))/(1-2*x)");
  }
}
