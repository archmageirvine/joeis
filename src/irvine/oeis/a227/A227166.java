package irvine.oeis.a227;

import irvine.oeis.FilteredHeronianAreas;

/**
 * A227166 Areas of indecomposable non-Pythagorean primitive integer Heronian triangles, sorted increasingly.
 * @author Gregory Morse
 */
public class A227166 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A227166() {
    super(true, (a, b, c, s, area) -> 2 * area % a != 0 && 2 * area % b != 0 && 2 * area % c != 0);
  }
}
