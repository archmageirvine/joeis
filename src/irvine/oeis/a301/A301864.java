package irvine.oeis.a301;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A301864 Decimal expansion of the probability of intersection of 2 random chords in a sphere when they are projected onto a plane that passes the center, where each chord is selected by 2 random points within the sphere.
 * @author Gregory Morse
 */
public class A301864 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A301864() {
    super(0, CR.ONE_THIRD.add(CR.valueOf(7007).divide(CR.PI.pow(2).multiply(1800))));
  }
}
