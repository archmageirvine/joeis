package irvine.oeis.a032;

import irvine.oeis.gf.EgfSequence;

/**
 * A032274 Number of labeled series-reduced dyslexic mobiles (polygon rooted trees) with n leaves (root has degree 0 or &gt;=2).
 * @author Sean A. Irvine
 */
public class A032274 extends EgfSequence {

  /** Construct the sequence. */
  public A032274() {
    super(1, "reversion((3*x-x^2/2+log(1-x))/2)");
  }
}
