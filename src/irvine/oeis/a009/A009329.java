package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009329 E.g.f. log(1+sin(tan(x))).
 * @author Sean A. Irvine
 */
public class A009329 extends EgfSequence {

  /** Construct the sequence. */
  public A009329() {
    super(0, "log(1+sin(tan(x)))");
  }
}
