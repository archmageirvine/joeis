package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052835 E.g.f.: 1/(1+log(1-x))-log(1-x).
 * @author Sean A. Irvine
 */
public class A052835 extends EgfSequence {

  /** Construct the sequence. */
  public A052835() {
    super(0, "(-log(-1/(-1+x))+log(-1/(-1+x))^2-1)/(-1+log(-1/(-1+x)))");
  }
}
