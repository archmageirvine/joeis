package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191364 E.g.f. (1+x)^((1-sqrt(1-4*x))/(2*x)).
 *
 * E.g.f.: (1+x)^((1-sqrt(1-4*x))/(2*x))
 * @author Georg Fischer
 */
public class A191364 extends EgfSequence {

  /** Construct the sequence. */
  public A191364() {
    super(0, "exp((log((1+x))*((1-sqrt((1-(4*x))))/(2*x))))");
  }
}
