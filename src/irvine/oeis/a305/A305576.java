package irvine.oeis.a305;

import irvine.math.z.Z;

/**
 * A305576 List points (x,y) having integer coordinates, sorted first by radial coordinate r and in case of ties, by polar angle 0 &lt;= phi &lt; 2*Pi in a polar coordinate system. Sequence gives y-coordinates.
 * @author Gregory Morse
 */
public class A305576 extends A305575 {

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(y);
  }
}
