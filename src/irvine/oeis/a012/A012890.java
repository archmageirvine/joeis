package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012890 Expansion of e.g.f. arctan(sin(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012890 extends EgfSequence {

  /** Construct the sequence. */
  public A012890() {
    super(0, "atan((sin(x)+log(1+x)))");
  }
}
