package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a269.A269160;
import irvine.oeis.a269.A269162;
import irvine.oeis.a269.A269167;
import irvine.oeis.a269.A269168;
import junit.framework.TestCase;

/**
 * Test reconstruction of Rule 30 predecessors and the tree permutation.
 * @author Gregory Morse
 */
public class RuleThirtyPredecessorTest extends TestCase {

  public void testPredecessors() {
    final int[] in = new int[4096];
    final A269160 rule = new A269160();
    for (int k = 1; k < 1024; ++k) {
      final int image = rule.a(k).intValueExact();
      assertEquals(0, in[image]);
      in[image] = k;
    }
    final Sequence seq = new A269162();
    for (final int k : in) {
      assertEquals(Z.valueOf(k), seq.next());
    }
  }

  public void testInverse() {
    final A269167 f = new A269167();
    final Sequence g = new A269168();
    for (int k = 1; k <= 64; ++k) {
      assertEquals(Z.valueOf(k), f.a(g.next()));
    }
  }
}
