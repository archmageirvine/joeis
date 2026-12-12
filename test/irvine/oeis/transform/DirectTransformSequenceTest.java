package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import junit.framework.TestCase;

/**
 * Tests composition of directly indexed and sequentially generated terms.
 * @author Gregory Morse
 */
public class DirectTransformSequenceTest extends TestCase {

  public void testInnerOffsetAlignment() {
    final DirectTransformSequence composed = new DirectTransformSequence(3,
      new LambdaSequence(0, n -> Z.valueOf(n).square()), new LambdaSequence(1, n -> Z.valueOf(2 * n)));
    assertEquals(3, composed.getOffset());
    assertEquals(Z.valueOf(36), composed.next());
    assertEquals(Z.valueOf(64), composed.next());
  }

  public void testRepeatedAndDecreasingOuterIndices() {
    final DirectTransformSequence composed = new DirectTransformSequence(0,
      DirectSequence.create(new LambdaSequence(1, n -> Z.valueOf(n + 10))), new LambdaSequence(0, n -> Z.valueOf(3 - n % 2)));
    assertEquals(Z.valueOf(13), composed.next());
    assertEquals(Z.valueOf(12), composed.next());
    assertEquals(Z.valueOf(13), composed.next());
  }
}
