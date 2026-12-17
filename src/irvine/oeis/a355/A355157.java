package irvine.oeis.a355;

import irvine.oeis.gf.EgfSequence;

/**
 * A355157 E.g.f.: exp(-x*tan(x)/2).
 * @author Georg Fischer
 */
public class A355157 extends EgfSequence {

  /** Construct the sequence. */
  public A355157() {
    super(0, 2, "exp((0-((x*tan(x))/2)))");
  }
}
