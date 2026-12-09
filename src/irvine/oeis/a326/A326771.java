package irvine.oeis.a326;

import irvine.oeis.triangle.LambdaArray;

/**
 * A326771 Array T(x, y), x, y &gt;= 0, read by increasing x+y and then increasing x: if A326764(x, y, z) = 0 for some z &gt;= 0, then T(x, y) = z, else T(x, y) = -1.
 * some z &gt;= 0, then T(x, y) = z, else T(x, y) = -1.
 * @author Gregory Morse
 */
public class A326771 extends LambdaArray {

  /** Construct the sequence. */
  public A326771() {
    super(0, 0, 0, -1, new CubeZeroLocations(CubeZeroLocations.Mode.INDEX)::zAt);
  }
}
