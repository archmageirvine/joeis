package irvine.oeis.a036;

import irvine.oeis.gf.EgfSequence;

/**
 * A036777 Number of labeled rooted trees with a degree constraint (described in the comments below).
 * @author Sean A. Irvine
 */
public class A036777 extends EgfSequence {

  /** Construct the sequence. */
  public A036777() {
    super(0, "reversion(x/(1+x+x^2/2+x^3/6+x^4/24+x^5/120))");
  }
}
