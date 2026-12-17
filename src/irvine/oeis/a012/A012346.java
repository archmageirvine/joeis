package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012346 E.g.f.: arcsinh(arcsin(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A012346 extends EgfSequence {

  /** Construct the sequence. */
  public A012346() {
    super(0, 2, "asinh((asin(x)^2))");
  }
}
