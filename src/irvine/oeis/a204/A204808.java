package irvine.oeis.a204;

import irvine.oeis.gf.EgfSequence;

/**
 * A204808 E.g.f.: 1/(cos(x)*exp(-x) - sin(x)*exp(x)).
 *
 * E.g.f.: 1/(cos(x)*exp(-x) - sin(x)*exp(x))
 * @author Georg Fischer
 */
public class A204808 extends EgfSequence {

  /** Construct the sequence. */
  public A204808() {
    super(0, "1/((cos(x)*exp((-x)))-(sin(x)*exp(x)))");
  }
}
