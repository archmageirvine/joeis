package irvine.oeis.a322;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A322809Test extends TestCase {

  public void testRepeatedKeys() {
    final A322809 seq = new A322809();
    for (final int value : new int[] {1, 2, 3, 4, 3, 5, 3, 6, 6}) {
      assertEquals(value, seq.next().intValueExact());
    }
  }
}
