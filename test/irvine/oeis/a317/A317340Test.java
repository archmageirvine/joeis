package irvine.oeis.a317;

import junit.framework.TestCase;

/**
 * Check the linear adjustment in A317340.
 * @author Gregory Morse
 */
public class A317340Test extends TestCase {

  public void testInitial() {
    final A317340 seq = new A317340();
    for (final int value : new int[] {1, 1, 5, 19}) {
      assertEquals(value, seq.next().intValueExact());
    }
  }
}
