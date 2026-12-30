package irvine.oeis.a326;

import irvine.math.z.Z;

/**
 * A326961 Number of set-systems covering n vertices where every vertex is the unique common element of some subset of the edges, also called covering T_1 set-systems.
 * @author Gregory Morse
 */
public class A326961 extends A326960 {

  @Override
  public Z next() {
    return super.next().divide2();
  }
}
