package irvine.oeis.a235;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A235690Test extends TestCase {

  public void testSemiprimes() {
    final A235690 seq = new A235690();
    for (int n = 2; n <= 500; ++n) {
      int count = 0;
      int k = n;
      for (int p = 2; p <= k; ++p) {
        while (k % p == 0) {
          k /= p;
          ++count;
        }
      }
      if (count == 2 && String.valueOf(n).chars().distinct().count() == 2) {
        assertEquals(n, seq.next().intValueExact());
      }
    }
  }
}
