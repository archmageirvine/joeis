package irvine.oeis.a326;

import irvine.oeis.triangle.LambdaArray;

/**
 * A326772 Array T(x, z), x, z &gt;= 0, read by increasing x+z and then increasing x: if A326764(x, y, z) = 0 for some y &gt;= 0, then T(x, z) = y, else T(x, z) = -1.
 * some y &gt;= 0, then T(x, z) = y, else T(x, z) = -1.
 * @author Gregory Morse
 */
public class A326772 extends LambdaArray {

  /** Construct the sequence. */
  public A326772() {
    super(0, 0, 0, -1, new CubeZeroLocations(CubeZeroLocations.Mode.INDEX)::yAt);
  }
}
