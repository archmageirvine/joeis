package irvine.oeis.a378;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A378048Test extends TestCase {

  public void testSmall() {
    final A378048 seq = new A378048();
    for (int k = 0; k < 10000; ++k) {
      if ((String.valueOf(k) + k * k).chars().distinct().count() <= 4) {
        assertEquals(k, seq.next().intValueExact());
      }
    }
  }
}
