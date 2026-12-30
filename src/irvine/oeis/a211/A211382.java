package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A211382 Number of intersections of diagonals in the exterior of a regular n-gon.
 * @author Gregory Morse
 */
public class A211382 extends LambdaSequence {

  /** Construct the sequence. */
  public A211382() {
    super(3, n -> RegularPolygonRegions.exterior(Math.toIntExact(n)));
  }
}
