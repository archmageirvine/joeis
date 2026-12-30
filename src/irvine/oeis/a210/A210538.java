package irvine.oeis.a210;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A210538 Least integer not occurring earlier, divisible by the n-th digit (or 10 for digit '0') of the sequence.
 * @author Gregory Morse
 */
public class A210538 extends LeastUnusedMultipleSequence {

  private final Queue<Integer> mDigits = new ArrayDeque<>();

  /** Construct the sequence. */
  public A210538() {
    super(10);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    if (j.compareTo(Z.TEN) >= 0) {
      final String s = j.toString();
      for (int k = j.equals(Z.TEN) ? 1 : 0; k < s.length(); ++k) {
        mDigits.add(s.charAt(k) - '0');
      }
    }
    final int d = mDigits.remove();
    return multiple(Z.valueOf(d == 0 ? 10 : d));
  }
}
