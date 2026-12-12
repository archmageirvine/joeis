package irvine.oeis.a356;

import irvine.oeis.a355.A355855;

/**
 * A356096 A family of triangles T(m), m &gt;= 0, read by triangles and then by rows; triangle T(0) is [1; 1, 1]; for m &gt;= 0, triangle T(m+1) is obtained by replacing each subtriangle [t; u, v] in T(m) by [t; 2*t-u, 2*t-v; 2*u-t, t+u+v, 2*v-t; u, 2*u-v, 2*v-u, v].
 * @author Gregory Morse
 */
public class A356096 extends A355855 {

  /** Construct the sequence. */
  public A356096() {
    super(0, 3, 2, -1);
  }
}
