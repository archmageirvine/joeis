package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a113.A113177;
import irvine.oeis.a374.A374209;
import junit.framework.TestCase;

/**
 * Tests the sparse Fibonacci carry algorithm against greedy decomposition.
 * @author Gregory Morse
 */
public class A374209Test extends TestCase {

  public void testGreedy() {
    final A113177 sums = new A113177();
    final A374209 sequence = new A374209();
    final List<Z> fibs = new ArrayList<>();
    fibs.add(Z.ONE);
    fibs.add(Z.TWO);
    for (int n = 1; n <= 300; ++n) {
      Z remaining = sums.next();
      while (fibs.get(fibs.size() - 1).compareTo(remaining) < 0) {
        final int index = fibs.size();
        fibs.add(fibs.get(index - 1).add(fibs.get(index - 2)));
      }
      long terms = 0;
      for (int k = fibs.size() - 1; k >= 0; --k) {
        final Z f = fibs.get(k);
        if (f.compareTo(remaining) <= 0) {
          remaining = remaining.subtract(f);
          ++terms;
        }
      }
      assertEquals("n=" + n, Z.valueOf(terms), sequence.next());
    }
  }
}
