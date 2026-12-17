package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245116 E.g.f.: (cos(x) + sin(x)*exp(x)) / (cos(x)*exp(x) - sin(x)).
 *
 * E.g.f.: (cos(x) + sin(x)*exp(x)) / (cos(x)*exp(x) - sin(x))
 * @author Georg Fischer
 */
public class A245116 extends EgfSequence {

  /** Construct the sequence. */
  public A245116() {
    super(0, "(cos(x)+(sin(x)*exp(x)))/((cos(x)*exp(x))-sin(x))");
  }
}
