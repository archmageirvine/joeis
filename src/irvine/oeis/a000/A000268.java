package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000268 E.g.f.: -log(1+log(1+log(1-x))).
 * @author Sean A. Irvine
 */
public class A000268 extends EgfSequence {

  /** Construct the sequence. */
  public A000268() {
    super(1, "-log(1+log(1+log(1-x)))");
  }
}
