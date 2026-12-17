package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013158 Expansion of e.g.f. tan(arctanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013158 extends EgfSequence {

  /** Construct the sequence. */
  public A013158() {
    super(0, "tan((atanh(x)+log(1+x)))");
  }
}
