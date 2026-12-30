package irvine.oeis.a211;

import irvine.oeis.Combiner;
import irvine.oeis.a006.A006561;

/**
 * A211383 Number of intersections of diagonals in the interior and exterior of a regular n-gon.
 * @author Gregory Morse
 */
public class A211383 extends Combiner {

  /** Construct the sequence. */
  public A211383() {
    super(3, new A006561().skip(2), new A211382(), ADD);
  }
}
