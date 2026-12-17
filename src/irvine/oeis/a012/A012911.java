package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012911 Expansion of e.g.f. log(arcsin(x) + exp(x)).
 * @author Sean A. Irvine
 */
public class A012911 extends EgfSequence {

  /** Construct the sequence. */
  public A012911() {
    super(0, "log((asin(x)+exp(x)))");
  }
}
