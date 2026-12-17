package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009639 E.g.f.: tan(log(1+tan(x))).
 * @author Sean A. Irvine
 */
public class A009639 extends EgfSequence {

  /** Construct the sequence. */
  public A009639() {
    super(0, "tan(log(1+tan(x)))");
  }
}
