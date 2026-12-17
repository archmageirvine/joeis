package irvine.oeis.a098;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.FiniteSequence;

/**
 * A098451 One of three ordered sets of positive integers that solves the minimal magic die puzzle.
 * @author Georg Fischer, Gregory Morse
 */
public class A098451 extends FiniteSequence {

  private static boolean partition(final int[] labels, final int used, final int face, final int start, final int left, final int sum) {
    if (left == 0) {
      // The final six labels have the right sum by construction.
      return sum == 0 && (face == 5 || partition(labels, used, face + 1, 0, face + 1, labels[20]));
    }
    for (int k = start; k < 20 && labels[k] <= sum; ++k) {
      final int bit = 1 << k;
      if ((used & bit) == 0 && partition(labels, used | bit, face, k + 1, left - 1, sum - labels[k])) {
        return true;
      }
    }
    return false;
  }

  private static void search(final List<int[]> solutions, final int[] labels, final int pos, final int first, final int sum) {
    final int left = 20 - pos;
    if (left == 0) {
      if (sum == 0 && partition(labels, 0, 2, 0, 2, labels[20])) {
        solutions.add(labels.clone());
      }
      return;
    }
    for (int k = first; k < labels[20] && left * k + left * (left - 1) / 2 <= sum; ++k) {
      labels[pos] = k;
      search(solutions, labels, pos + 1, k + 1, sum - k);
    }
  }

  private static int[] solution(final int index) {
    final List<int[]> solutions = new ArrayList<>();
    final int[] labels = new int[21];
    // The singleton face fixes the sum. The other five faces use
    // twenty distinct positive labels, so their total is at least 210.
    for (int sum = 210 / 5; solutions.isEmpty(); ++sum) {
      labels[20] = sum;
      search(solutions, labels, 0, 1, 5 * sum);
    }
    return solutions.get(index);
  }

  protected A098451(final int index) {
    super(1, FINITE, solution(index));
  }

  /** Construct the sequence. */
  public A098451() {
    this(1);
  }
}
