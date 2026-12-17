package irvine.oeis.a225;

import irvine.oeis.gf.EgfSequence;

/**
 * A225689 E.g.f.: sec(x)^2*tan(x)+sec(x)*tan(x)^2.
 *
 * E.g.f.: sec(x)^2*tan(x)+sec(x)*tan(x)^2
 * @author Georg Fischer
 */
public class A225689 extends EgfSequence {

  /** Construct the sequence. */
  public A225689() {
    super(0, "((sec(x)^2)*tan(x))+(sec(x)*(tan(x)^2))");
  }
}
