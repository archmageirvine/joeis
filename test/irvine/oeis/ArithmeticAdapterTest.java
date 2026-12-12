package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a140.A140812;
import irvine.oeis.a153.A153087;
import junit.framework.TestCase;

/**
 * Tests for consecutive block sums and arithmetic adapters.
 * @author Gregory Morse
 */
public class ArithmeticAdapterTest extends TestCase {

  public void testConsecutiveBlocks() {
    final Sequence seq = new ConsecutiveBlockSumSequence(7, new A000027(), 3);
    assertEquals(7, seq.getOffset());
    assertEquals(Z.SIX, seq.next());
    assertEquals(Z.valueOf(15), seq.next());
    assertEquals(Z.valueOf(24), seq.next());
  }

  public void testFiniteBlocks() {
    final Sequence seq = new ConsecutiveBlockSumSequence(0, new FiniteSequence(1, 2, 3), 2);
    assertEquals(Z.THREE, seq.next());
    assertNull(seq.next());
    assertNull(seq.next());
  }

  public void testDisjointBernoulliDenominatorBlocks() {
    final Sequence pairs = new A140812();
    final Sequence triples = new A153087();
    assertEquals(Z.THREE, pairs.next());
    assertEquals(Z.NINE, pairs.next());
    assertEquals(Z.SIX, triples.next());
    assertEquals(Z.valueOf(66), triples.next());
  }
}
