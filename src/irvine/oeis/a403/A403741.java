package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A370764.
 * @author Sean A. Irvine
 */
public class A403741 extends GfSequence {

  /** Construct the sequence. */
  public A403741() {
    super(1, "2*A004111(x) - A004111(x)^2");
  }
}
