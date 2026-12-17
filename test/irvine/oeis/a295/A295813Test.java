package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.a296.A296173;
import junit.framework.TestCase;

/**
 * Test the first nonlinear coefficients of series reversion.
 * @author Gregory Morse
 */
public class A295813Test extends TestCase {

  public void testInverse() {
    final A296173 f = new A296173();
    final A295813 g = new A295813();
    assertEquals(Z.ONE, f.next());
    assertEquals(Z.ONE, g.next());
    final Z b = f.next();
    assertEquals(b.negate(), g.next());
    assertEquals(b.square().multiply2().subtract(f.next()), g.next());
  }
}
