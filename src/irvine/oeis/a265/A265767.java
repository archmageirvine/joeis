package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265767
 * @author Gregory Morse
 */
public class A265767 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265767() {
    super(new Q(5), Side.UPPER, true);
  }
}
