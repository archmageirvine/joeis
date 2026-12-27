package irvine.oeis.a355;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a062.A062237;

/**
 * A355377 Numbers k such that the concatenation of digits included in the sum and product of the digits of the number k is an anagram of the number k, and digits of the number are sorted in nondecreasing order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A355377 extends FiniteSequence {

  /** Construct the sequence. */
  public A355377() {
    super(1, FINITE, new int[0]);
    // Sorting preserves the digit sum and product unless a leading zero is lost.
    final TreeSet<Z> terms = new TreeSet<>();
    final A062237 seq = new A062237();
    Z k;
    while ((k = seq.next()) != null) {
      if (Functions.DIGIT_MIN.i(k) != 0) {
        terms.add(Functions.DIGIT_SORT_ASCENDING.z(k));
      }
    }
    for (final Z n : terms) {
      add(n);
    }
  }
}
