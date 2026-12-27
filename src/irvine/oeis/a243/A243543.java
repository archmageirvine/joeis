package irvine.oeis.a243;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A243543 Smallest number whose list of divisors contains n distinct digits (in base 10).
 * @author Georg Fischer, Gregory Morse
 */
public class A243543 extends FiniteSequence {

  /** Construct the sequence. */
  public A243543() {
    super(1, FINITE, new Z[0]);
    final int[] least = new int[11];
    int toDo = 10;
    for (int n = 1; toDo > 0; ++n) {
      int mask = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        for (int k = d.intValue(); k != 0; k /= 10) {
          mask |= 1 << (k % 10);
        }
      }
      final int count = Integer.bitCount(mask);
      if (least[count] == 0) {
        least[count] = n;
        --toDo;
      }
    }
    for (int k = 1; k <= 10; ++k) {
      add(Z.valueOf(least[k]));
    }
  }
}
