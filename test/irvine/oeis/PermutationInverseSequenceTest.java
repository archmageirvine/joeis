package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Verify the offset and that large permutation keys remain available.
 * @author Gregory Morse
 */
public class PermutationInverseSequenceTest extends TestCase {

  public void testBeyondOldKeyLimit() {
    final Z first = Z.ONE.shiftLeft(49);
    final Sequence permutation = new PrependSequence(3, new LambdaSequence(2, n -> first.add(n)),
      first.add(1), first);
    final Sequence inverse = new PermutationInverseSequence(0, permutation, first);
    assertEquals(Z.FOUR, inverse.next());
    assertEquals(Z.THREE, inverse.next());
    assertEquals(Z.FIVE, inverse.next());
  }
}
