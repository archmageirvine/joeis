package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012409 E.g.f. sin(arctan(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012409 extends EgfSequence {

  /** Construct the sequence. */
  public A012409() {
    super(0, "sin((atan(x)*exp(x)))");
  }
}
