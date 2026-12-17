package irvine.oeis;

import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check termination and the first level at which all three restrictions apply.
 * @author Gregory Morse
 */
public class FinitePermutationAvoidanceTest extends TestCase {

  public void testPatterns() {
    final List<Z> counts = FinitePermutationAvoidance.count("2143");
    assertTrue(counts.size() <= 10);
    assertEquals(Z.valueOf(21), counts.get(4));
  }
}
