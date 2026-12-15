package irvine.oeis;

import irvine.oeis.a115.A115837;
import irvine.oeis.a115.A115838;
import irvine.oeis.a115.A115839;
import irvine.oeis.a115.A115840;
import irvine.oeis.a115.A115841;
import irvine.oeis.a115.A115842;
import irvine.oeis.a115.A115843;
import irvine.oeis.a115.A115844;
import junit.framework.TestCase;

/**
 * Check the counts strictly below successive multiples of k.
 * @author Gregory Morse
 */
public class SelfDescribingCountsTest extends TestCase {

  public void testCounts() {
    int k = 3;
    for (final Sequence seq : new Sequence[] {new A115837(), new A115838(), new A115839(), new A115840(), new A115841(), new A115842(), new A115843(), new A115844()}) {
      final int[] terms = new int[1001];
      for (int j = 0; j < terms.length; ++j) {
        terms[j] = seq.next().intValueExact();
      }
      int count = 0;
      for (int n = 1; n <= 100; ++n) {
        while (terms[count] < k * n) {
          ++count;
        }
        assertEquals(terms[n - 1], count);
        assertEquals(k * n, terms[count]);
      }
      ++k;
    }
  }
}
