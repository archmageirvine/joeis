package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245140 E.g.f.: (cosh(2*x) + sinh(2*x)*cosh(x)) / (cosh(x) - sinh(x)*cosh(2*x)).
 *
 * E.g.f.: (cosh(x)*cosh(2*x) + sinh(x) + sinh(2*x)) / (1 - sinh(x)*sinh(2*x))
 * @author Georg Fischer
 */
public class A245140 extends EgfSequence {

  /** Construct the sequence. */
  public A245140() {
    super(0, "(((cosh(x)*cosh((2*x)))+sinh(x))+sinh((2*x)))/(1-(sinh(x)*sinh((2*x))))");
  }
}
