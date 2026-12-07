package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.GeneratingFunctionTriangle;
import junit.framework.TestCase;

/**
 * Tests for coefficient order, triangular constraints, and output offsets.
 * @author Gregory Morse
 */
public class RationalGeneratingFunctionTriangleTest extends TestCase {

  public void testSkewPascal() {
    final GeneratingFunctionTriangle seq = new GeneratingFunctionTriangle("1", "1,-2,-1");
    seq.setOffset(1);
    assertEquals(1, seq.getOffset());
    // Substituting u=x*y and v=x into 1/(1-u-2*v) reads rows downward.
    for (int n = 0; n <= 24; ++n) {
      for (int k = 0; k <= n; ++k) {
        assertEquals(Binomial.binomial(n, k).shiftLeft(n - k), seq.next());
      }
    }
  }

  public void testPolynomialRows() {
    final Sequence seq = new GeneratingFunctionTriangle("1", "1,-1,-1,0,1,0");
    // 1/((1-x)*(1-x*y)) has every coefficient equal to one on the cone.
    for (int n = 0; n < 150; ++n) {
      assertEquals(Z.ONE, seq.next());
    }
  }
}
