package irvine.oeis.a217;

import irvine.oeis.gf.EgfSequence;

/**
 * A217033 Expansion of e.g.f. 1/(1 - log(1 - log(1-x))).
 *
 * E.g.f.: 1/(1-log(1-log(1-x)))
 * @author Georg Fischer
 */
public class A217033 extends EgfSequence {

  /** Construct the sequence. */
  public A217033() {
    super(0, "1/(1-log((1-log((1-x)))))");
  }
}
