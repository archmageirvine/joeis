package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Nonnegative integers obtainable from copies of one number using the four basic operations.
 * @author Gregory Morse
 */
public class RepeatedOperandSequence extends FiniteSequence {

  private static Set<Z> values(final int operand, final int copies) {
    final ArrayList<Set<Q>> rows = new ArrayList<>();
    rows.add(Set.of());
    rows.add(Set.of(new Q(operand)));
    for (int n = 2; n <= copies; ++n) {
      final Set<Q> row = new HashSet<>();
      // Split at the final operation. Both orders occur, including for subtraction and division.
      for (int k = 1; k < n; ++k) {
        for (final Q x : rows.get(k)) {
          for (final Q y : rows.get(n - k)) {
            row.add(x.add(y));
            row.add(x.subtract(y));
            row.add(x.multiply(y));
            if (!y.isZero()) {
              row.add(x.divide(y));
            }
          }
        }
      }
      rows.add(row);
    }
    final TreeSet<Z> result = new TreeSet<>();
    for (final Q value : rows.get(copies)) {
      if (value.isInteger() && value.signum() >= 0) {
        result.add(value.toZ());
      }
    }
    return result;
  }

  /**
   * Construct the sequence.
   * @param operand repeated number
   * @param copies number of occurrences
   */
  protected RepeatedOperandSequence(final int operand, final int copies) {
    super(1, FINITE, values(operand, copies));
  }
}
