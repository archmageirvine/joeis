package irvine.oeis.a301;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A301863 Decimal expansion of the probability of intersection of 2 random chords in a circle, where each chord is selected by 2 random points within the circle.
 * @author Gregory Morse
 */
public class A301863 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A301863() {
    super(0, CR.ONE_THIRD.add(CR.valueOf(245).divide(CR.PI.pow(2).multiply(72))));
  }
}
