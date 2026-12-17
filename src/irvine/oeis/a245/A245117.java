package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245117 E.g.f.: (cos(2*x) + sin(2*x)*exp(x)) / (cos(2*x)*exp(x) - sin(2*x)).
 *
 * E.g.f.: (cos(2*x) + sin(2*x)*exp(x)) / (cos(2*x)*exp(x) - sin(2*x))
 * @author Georg Fischer
 */
public class A245117 extends EgfSequence {

  /** Construct the sequence. */
  public A245117() {
    super(0, "(cos((2*x))+(sin((2*x))*exp(x)))/((cos((2*x))*exp(x))-sin((2*x)))");
  }
}
