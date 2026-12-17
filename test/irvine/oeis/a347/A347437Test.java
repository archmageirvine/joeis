package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001055;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A347437Test extends TestCase {

  public void testSquares() {
    final Sequence integral = new A347437();
    final Sequence inverse = new A347439();
    final Sequence squares = new A347458();
    final Sequence reciprocal = new A347459();
    final Sequence equal = new A347438();
    final Sequence partitions = new A001055();
    for (int n = 1; n <= 25; ++n) {
      final int skip = 2 * n - 2;
      assertEquals(integral.skip(skip).next(), squares.next());
      assertEquals(inverse.skip(skip).next(), reciprocal.next());
      assertEquals(partitions.next(), equal.skip(skip).next());
    }
  }

  public void testComplement() {
    final Sequence seq = new A347456();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.skip(3).next());
  }
}
