package irvine.oeis.a073;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A073420 G.f.: 1/B(x) where B(x) = g.f. for A072964.
 * @author Sean A. Irvine
 */
public class A073420 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A073420() {
    super(0, "1/A072964(x)");
  }
}
