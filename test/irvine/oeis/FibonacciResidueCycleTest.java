package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001175;
import junit.framework.TestCase;

/**
 * Cross-check the CRT gap cycle against a direct scan of a full period.
 * @author Gregory Morse
 */
public class FibonacciResidueCycleTest extends TestCase {

  public void testFixedResidueGapCycle() {
    for (int n = 1; n <= 80; ++n) {
      final int length = Functions.LCM.i(n, A001175.pisanoPeriod(n));
      final List<Integer> positions = new ArrayList<>();
      int a = 0;
      int b = 1 % n;
      for (int k = 0; k < length; ++k) {
        if (a == k % n) {
          positions.add(k);
        }
        final int c = (a + b) % n;
        a = b;
        b = c;
      }
      positions.add(length);
      final int m = positions.size() - 1;
      for (int k = 1; k <= m; ++k) {
        if (m % k == 0) {
          boolean repeats = true;
          for (int j = k; j < m && repeats; ++j) {
            repeats = positions.get(j + 1) - positions.get(j) == positions.get(j % k + 1) - positions.get(j % k);
          }
          if (repeats) {
            assertEquals("n=" + n, Z.valueOf(k), FibonacciResidueCycle.fixedResidueGapCycle(n));
            break;
          }
        }
      }
    }
  }
}
