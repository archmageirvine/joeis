package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265761
 * @author Gregory Morse
 */
public class A265761 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265761() {
    super(new Q(3, 2), Side.BOTH, true);
  }
}
