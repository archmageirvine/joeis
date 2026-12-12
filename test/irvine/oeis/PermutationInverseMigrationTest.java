package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test permutation origins and deferred inverse entries.
 * @author Gregory Morse
 */
public class PermutationInverseMigrationTest extends TestCase {

  public void testZeroOrigin() {
    final Sequence parent = new LambdaSequence(0, n -> Z.valueOf(n ^ 1));
    final Sequence inverse = new PermutationInverseSequence(0, parent, Z.ZERO);
    assertEquals(0, inverse.getOffset());
    for (long n = 0; n < 100; ++n) {
      assertEquals(Z.valueOf(n ^ 1), inverse.next());
    }
  }

  public void testOneOrigin() {
    final Sequence parent = new LambdaSequence(1, n -> Z.valueOf(((n - 1) ^ 1) + 1));
    final Sequence inverse = new PermutationInverseSequence(1, parent, Z.ONE);
    assertEquals(1, inverse.getOffset());
    assertEquals(Z.TWO, inverse.next());
    assertEquals(Z.ONE, inverse.next());
    assertEquals(Z.FOUR, inverse.next());
    assertEquals(Z.THREE, inverse.next());
  }

  public void testLargeDeferredKey() {
    final Z first = Z.ONE.shiftLeft(49);
    final Sequence parent = new PrependSequence(1, new LambdaSequence(3, n -> first.add(n - 1)),
      first.add(1), first);
    final Sequence inverse = new PermutationInverseSequence(1, parent, first);
    assertEquals(Z.TWO, inverse.next());
    assertEquals(Z.ONE, inverse.next());
    assertEquals(Z.THREE, inverse.next());
  }
}
