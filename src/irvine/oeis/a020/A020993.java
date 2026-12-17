package irvine.oeis.a020;

import java.util.TreeSet;

import irvine.oeis.FiniteSequence;

/**
 * A020993 List of scores that can be achieved with four darts all of which hit a dartboard with regions labeled 1, 5, 10, 25.
 * @author Georg Fischer
 */
public class A020993 extends FiniteSequence {

  private static int[] scores() {
    final TreeSet<Integer> totals = new TreeSet<>();
    final int[] regions = {1, 5, 10, 25};
    for (final int i : regions) {
      for (final int j : regions) {
        for (final int k : regions) {
          for (final int l : regions) {
            totals.add(i + j + k + l);
          }
        }
      }
    }
    return totals.descendingSet().stream().mapToInt(Integer::intValue).toArray();
  }

  /** Construct the sequence. */
  public A020993() {
    super(0, FINITE, scores());
  }
}
