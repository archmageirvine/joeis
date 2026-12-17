package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191817 E.g.f. sin(arctan(log(1+x))).
 *
 * E.g.f.: sin(arctan(log(1+x)))
 * @author Georg Fischer
 */
public class A191817 extends EgfSequence {

  /** Construct the sequence. */
  public A191817() {
    super(0, "sin(atan(log((1+x))))");
  }
}
