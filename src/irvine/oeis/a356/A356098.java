package irvine.oeis.a356;

import irvine.oeis.a355.A355855;

/**
 * A356098 A family of triangles T(m), m &gt;= 0, read by triangles and then by rows; triangle T(0) is [1; 1, 1]; for m &gt;= 0, triangle T(m+1) is obtained by replacing each subtriangle [t; u, v] in T(m) by [t; t-u, t-v; u-t, t+u+v, v-t; u, u-v, v-u, v].
 * @author Gregory Morse
 */
public class A356098 extends A355855 {

  /** Construct the sequence. */
  public A356098() {
    super(0, 3, 1, -1);
  }
}
