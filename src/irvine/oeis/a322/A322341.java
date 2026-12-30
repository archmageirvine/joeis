package irvine.oeis.a322;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A322341 The number of digits used in the sequence up to a(n) [a(n) included] is a multiple of a(n). The sequence starts with a(1) = 1 and is always extended with the smallest integer not yet present in the sequence that does not lead to a contradiction.
 * @author Gregory Morse
 */
public class A322341 extends Sequence1 {

  private final HashSet<Long> mUsed = new HashSet<>();
  private long mDigits = 0;

  @Override
  public Z next() {
    for (int d = 1; ; ++d) {
      final long total = Math.addExact(mDigits, d);
      if (Functions.DIGIT_LENGTH.i(total) < d) {
        return null;
      }
      for (final Z x : Jaguar.factor(total).divisorsSorted()) {
        if (Functions.DIGIT_LENGTH.i(x) == d && mUsed.add(x.longValue())) {
          mDigits = total;
          return x;
        }
      }
    }
  }
}
