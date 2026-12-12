package irvine.oeis.a307;

import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.oeis.RadialEisensteinSequence;

/**
 * A307017 List coordinates (x,y) of the points in an hexagonal grid, sorted first by radial coordinate r and in case of ties, by polar angle 0 &lt;= phi &lt; 2*Pi in a polar coordinate system. Sequence gives the third coordinate in a barycentric coordinate system.
 * @author Gregory Morse
 */
public class A307017 extends RadialEisensteinSequence {

  /** Construct the sequence. */
  public A307017() {
    super(Point::x);
  }
}
