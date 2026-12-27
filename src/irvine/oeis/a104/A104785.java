package irvine.oeis.a104;

import java.util.TreeMap;
import java.util.function.BinaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a047.A047841;

/**
 * A104785 a(n) = number of members of A047841 with n digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104785 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param update how to accumulate numbers of a given length
   */
  protected A104785(final BinaryOperator<Z> update) {
    super(1, FINITE, new Z[0]);
    final TreeMap<Integer, Z> values = new TreeMap<>();
    for (final Z t : new A047841().getInitTerms()) {
      final int len = Functions.DIGIT_LENGTH.i(t);
      values.put(len, update.apply(values.getOrDefault(len, Z.ZERO), t));
    }
    for (int n = 1; n <= values.lastKey(); ++n) {
      add(values.getOrDefault(n, Z.ZERO));
    }
  }

  /** Construct the sequence. */
  public A104785() {
    this((count, t) -> count.add(1));
  }
}
