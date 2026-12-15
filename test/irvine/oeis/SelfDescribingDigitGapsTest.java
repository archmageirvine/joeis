package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the gaps directly in the concatenated decimal string.
 * @author Gregory Morse
 */
public class SelfDescribingDigitGapsTest extends TestCase {

  public void testGaps() {
    for (int d = 0; d < 10; ++d) {
      final Sequence seq = new SelfDescribingDigitGaps(d);
      final Set<Z> seen = new HashSet<>();
      final StringBuilder digits = new StringBuilder();
      final Z[] terms = new Z[500];
      for (int k = 0; k < terms.length; ++k) {
        terms[k] = seq.next();
        assertTrue(seen.add(terms[k]));
        digits.append(terms[k]);
      }
      final String digit = String.valueOf(d);
      int prev = digits.indexOf(digit);
      int index = 0;
      int pos;
      while ((pos = digits.indexOf(digit, prev + 1)) >= 0) {
        assertEquals(terms[index++], Z.valueOf(pos - prev - 1));
        prev = pos;
      }
      assertTrue(index > 10);
    }
  }
}
