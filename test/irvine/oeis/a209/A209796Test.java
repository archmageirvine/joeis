package irvine.oeis.a209;

import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A209796Test extends TestCase {

  public void testDuplicates() {
    final A209796 exact = new A209796();
    final A209951 atMost = new A209951();
    final A209727 distinct = new A209727();
    // On a single block the conditions partition the possibilities.
    assertEquals(exact.next().add(distinct.next().multiply2()), atMost.next());
    // Two adjacent blocks can instead satisfy different conditions.
    assertEquals(Z.valueOf(204), exact.next());
    assertEquals(Z.valueOf(258), atMost.next());
  }
}
