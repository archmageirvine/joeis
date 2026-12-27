package irvine.oeis.a300;

import irvine.oeis.a286.A286457;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A300247 Restricted growth sequence transform of A286457(n), filter combining A078898(n) and A246277(n).
 * @author Gregory Morse
 */
public class A300247 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A300247() {
    super(1, new A286457());
  }
}
