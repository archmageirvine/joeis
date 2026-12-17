package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009203 Expansion of exp(sin(tan(x))).
 * @author Sean A. Irvine
 */
public class A009203 extends EgfSequence {

  /** Construct the sequence. */
  public A009203() {
    super(0, "exp(sin(tan(x)))");
  }
}
