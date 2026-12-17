package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245155 E.g.f.: (cosh(3*x) + sinh(3*x)*cosh(x)) / (cosh(x) - sinh(x)*cosh(3*x)).
 *
 * E.g.f.: (cosh(x)*cosh(3*x) + sinh(x) + sinh(3*x)) / (1 - sinh(x)*sinh(3*x))
 * @author Georg Fischer
 */
public class A245155 extends EgfSequence {

  /** Construct the sequence. */
  public A245155() {
    super(0, "(((cosh(x)*cosh((3*x)))+sinh(x))+sinh((3*x)))/(1-(sinh(x)*sinh((3*x))))");
  }
}
