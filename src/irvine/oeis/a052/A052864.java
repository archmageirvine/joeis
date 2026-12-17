package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052864 E.g.f.: (log(1-x))^2/(1+log(1-x)).
 * @author Sean A. Irvine
 */
public class A052864 extends EgfSequence {

  /** Construct the sequence. */
  public A052864() {
    super(0, "-log(-1/(-1+x))^2/(-1+log(-1/(-1+x)))");
  }
}
