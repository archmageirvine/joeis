package irvine.oeis.a070;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A070273 Number of letters in the English names of the planets (in order from smallest orbit to largest) in 2002.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A070273 extends FiniteSequence {

  /** Construct the sequence. */
  public A070273() {
    super(1, FINITE, new Z[0]);
    for (final String planet : new String[] {"Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto"}) {
      add(Z.valueOf(planet.length()));
    }
  }
}
