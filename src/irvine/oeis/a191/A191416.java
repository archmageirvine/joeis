package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191416 E.g.f. 1/(1-sin(x))^x.
 *
 * E.g.f.: 1/(1-sin(x))^x
 * @author Georg Fischer
 */
public class A191416 extends EgfSequence {

  /** Construct the sequence. */
  public A191416() {
    super(0, "1/exp((log((1-sin(x)))*x))");
  }
}
