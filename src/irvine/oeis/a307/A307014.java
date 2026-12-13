package irvine.oeis.a307;

import irvine.oeis.RadialEisensteinSequence;

/**
 * A307014 List coordinates (x,y) of the points in an hexagonal grid, sorted first by radial coordinate r and in case of ties, by polar angle 0 &lt;= phi &lt; 2*Pi in a polar coordinate system. Sequence gives the first coordinate in a barycentric coordinate system.
 * @author Gregory Morse
 */
public class A307014 extends RadialEisensteinSequence {

  /** Construct the sequence. */
  public A307014() {
    super(p -> p.x() - p.y());
  }
}
