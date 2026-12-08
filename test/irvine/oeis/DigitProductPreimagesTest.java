package irvine.oeis;

import irvine.oeis.a096.A096972;
import irvine.oeis.a230.A230106;
import junit.framework.TestCase;

/**
 * Test the digit-product preimage census.
 * @author Gregory Morse
 */
public class DigitProductPreimagesTest extends TestCase {

  public void testCounts() {
    final Sequence fromZero = new A230106();
    final Sequence fromOne = new A096972();
    final int[] hits = new int[14000];
    for (int k = 1; k < hits.length; ++k) {
      int p = 1;
      for (final char c : Integer.toString(k).toCharArray()) {
        p *= c == '0' ? 1 : c - '0';
      }
      if (k + p < hits.length) {
        ++hits[k + p];
      }
    }
    for (int k = 0; k < hits.length; ++k) {
      assertEquals(hits[k], fromZero.next().intValueExact());
      if (k != 0) {
        assertEquals(hits[k], fromOne.next().intValueExact());
      }
    }
  }
}
