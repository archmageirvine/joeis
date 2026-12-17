package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245166 E.g.f.: (cosh(3*x) + sinh(3*x)*cosh(2*x)) / (cosh(2*x) - sinh(2*x)*cosh(3*x)).
 *
 * E.g.f.: (cosh(2*x)*cosh(3*x) + sinh(2*x) + sinh(3*x)) / (1 - sinh(2*x)*sinh(3*x))
 * @author Georg Fischer
 */
public class A245166 extends EgfSequence {

  /** Construct the sequence. */
  public A245166() {
    super(0, "(((cosh((2*x))*cosh((3*x)))+sinh((2*x)))+sinh((3*x)))/(1-(sinh((2*x))*sinh((3*x))))");
  }
}
