package irvine.oeis.a356;

import irvine.oeis.a355.A355855;

/**
 * A356002 A family of triangles T(m), m &gt;= 0, read by triangles and then by rows; triangle T(0) is [1; 1, 1]; for m &gt;= 0, triangle T(m+1) is obtained by replacing each subtriangle [t; u, v] in T(m) by [t; 2*t+u, 2*t+v; t+2*u, t+u+v, t+2*v; u, 2*u+v, u+2*v, v].
 * @author Gregory Morse
 */
public class A356002 extends A355855 {

  /** Construct the sequence. */
  public A356002() {
    super(0, 3, 2, 1);
  }
}
