package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265809
 * @author Gregory Morse
 */
public class A265809 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265809() {
    super(CR.PI, Side.LOWER, false);
  }
}
