package irvine.oeis.a124;

import irvine.oeis.gf.EgfSequence;

/**
 * A124214 E.g.f.: exp(x) / (2 - exp(3*x))^(1/3).
 *
 * E.g.f.: exp(x) / (2 - exp(3*x))^(1/3)
 * @author Georg Fischer
 */
public class A124214 extends EgfSequence {

  /** Construct the sequence. */
  public A124214() {
    super(0, "exp(x)/exp((log((2-exp((3*x))))*(1/3)))");
  }
}
