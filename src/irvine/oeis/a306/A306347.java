package irvine.oeis.a306;

import irvine.oeis.gf.EgfSequence;

/**
 * A306347 Expansion of e.g.f. exp((sin(x) + sinh(x))/2).
 * @author Sean A. Irvine
 */
public class A306347 extends EgfSequence {

  /** Construct the sequence. */
  public A306347() {
    super(0, "exp(((sin(x)+sinh(x))/2))");
  }
}
