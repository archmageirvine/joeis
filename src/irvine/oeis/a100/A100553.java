package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.util.ArrayList;
import java.util.List;

/**
 * A100553 Prime numbers (including 1) whose number of digits is a power of 2, all digits from the set {1,2,3,5,7}, such that each half of the number is already in this sequence.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A100553 extends FiniteSequence {

  /** Construct the sequence. */
  public A100553() {
    super(1, FINITE, new Z[0]);
    List<Z> row = new ArrayList<>();
    for (int k = 1; k < 10; ++k) {
      if (k == 1 || Z.valueOf(k).isPrime()) {
        row.add(Z.valueOf(k));
      }
    }
    for (Z place = Z.TEN; !row.isEmpty(); place = place.square()) {
      final List<Z> next = new ArrayList<>();
      for (final Z a : row) {
        add(a);
        for (final Z b : row) {
          final Z t = a.multiply(place).add(b);
          if (t.isProbablePrime()) {
            next.add(t);
          }
        }
      }
      row = next;
    }
  }
}
