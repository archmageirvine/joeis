package irvine.oeis.a184;

import irvine.math.api.Matrix;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A184187Test extends TestCase {

  public void testStar() {
    final Matrix<Z> d = A184187.matrix(8, A184187.Type.DISTANCE);
    final Matrix<Z> l = A184187.matrix(8, A184187.Type.LAPLACIAN);
    final Matrix<Z> a = A184187.matrix(8, A184187.Type.ADJACENCY);
    assertEquals(Z.TWO, d.get(1, 2));
    assertEquals(Z.ONE, a.get(0, 3));
    assertEquals(Z.ZERO, a.get(1, 2));
    assertEquals(Z.THREE, l.get(0, 0));
    assertEquals(Z.NEG_ONE, l.get(1, 0));
  }
}
