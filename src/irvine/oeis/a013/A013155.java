package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013155 Expansion of e.g.f. exp(arctanh(x)+log(x+1)).
 * @author Sean A. Irvine
 */
public class A013155 extends EgfSequence {

  /** Construct the sequence. */
  public A013155() {
    super(0, "exp((atanh(x)+log(1+x)))");
  }
}
