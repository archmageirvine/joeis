package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012263 Expansion of e.g.f. exp(arctanh(arctanh(x))).
 * @author Sean A. Irvine
 */
public class A012263 extends EgfSequence {

  /** Construct the sequence. */
  public A012263() {
    super(0, "exp(atanh(atanh(x)))");
  }
}
