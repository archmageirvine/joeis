package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009806 Expansion of tanh(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009806 extends EgfSequence {

  /** Construct the sequence. */
  public A009806() {
    super(0, "tanh(tan(log(1+x)))");
  }
}
