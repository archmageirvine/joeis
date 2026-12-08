package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests bounded steps against literal words and labelled Hamilton paths.
 * @author Gregory Morse
 */
public class BoundedStepPermutationsTest extends TestCase {

  private static long literal(final int[] counts, final int left, final int last, final int step) {
    if (left == 0) {
      return 1;
    }
    long count = 0;
    for (int x = 0; x < counts.length; ++x) {
      if (counts[x] != 0 && (last < 0 || Math.abs(last - x) <= step)) {
        --counts[x];
        count += literal(counts, left - 1, x, step);
        ++counts[x];
      }
    }
    return count;
  }

  private static Z literal(final int n, final int copies, final int step) {
    final int[] counts = new int[n];
    Arrays.fill(counts, copies);
    return Z.valueOf(literal(counts, n * copies, -1, step));
  }

  public void testForest() {
    for (int n = 2; n <= 6; ++n) {
      for (int copies = 1; copies <= 2; ++copies) {
        for (int step = 1; step <= Math.min(4, n - 1); ++step) {
          final Z count = literal(n, copies, step);
          assertEquals(count.multiply(Functions.FACTORIAL.z(copies).pow(n)),
            BoundedStepPermutations.labelledPaths(n, copies, step));
          assertEquals(count, BoundedStepPermutations.count(n, copies, step));
        }
      }
    }
  }

  public void testUnitSteps() {
    for (int copies = 1; copies <= 5; ++copies) {
      for (int n = 1; n <= 4; ++n) {
        assertEquals(literal(n, copies, 1), BoundedStepPermutations.onLine(n, copies));
      }
    }
  }

  public void testDenseWords() {
    for (int n = 3; n <= 4; ++n) {
      for (int copies = 3; copies <= 4; ++copies) {
        assertEquals(literal(n, copies, 2), BoundedStepPermutations.count(n, copies, 2));
      }
    }
    assertEquals(Z.ONE, BoundedStepPermutations.count(0, 3, 2));
    assertEquals(Z.ONE, BoundedStepPermutations.count(3, 0, 2));
  }

  public void testStreaming() {
    for (int copies = 1; copies <= 3; ++copies) {
      final Sequence seq = new BoundedStepPermutations(copies, 2);
      for (int n = 0; n <= 4; ++n) {
        assertEquals(literal(n, copies, 2), seq.next());
      }
    }
  }

  public void testBridge() {
    for (int n = 5; n <= 6; ++n) {
      for (int copies = 1; copies <= 2; ++copies) {
        assertEquals(literal(n, copies, n - 3), BoundedStepPermutations.count(n, copies, n - 3));
      }
    }
  }

  public void testRookTransfer() {
    for (int n = 4; n <= 7; ++n) {
      for (int copies = 1; copies <= 3; ++copies) {
        assertEquals(BoundedStepPermutations.count(n, copies, 2), BoundedWordRookTransfer.count(n, copies, 2));
      }
    }
  }

  public void testWordPower() {
    for (int copies = 1; copies <= 3; ++copies) {
      assertEquals(BoundedStepPermutations.count(7, copies, 3), BoundedWordPower.count(6, copies, 2, copies + 1));
    }
  }
}
