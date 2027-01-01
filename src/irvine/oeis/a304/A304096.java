package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304096 Number of Lucas numbers larger than 3 (4, 7, 11, 18, ...) that divide n.
 * @author Gregory Morse
 */
public class A304096 extends LambdaSequence {

  /** Construct the sequence. */
  public A304096() {
    super(1, n -> {
      long count = 0;
      for (int k = 3; ; ++k) {
        final Z l = Functions.LUCAS.z(k);
        if (k > 0 && l.compareTo(Z.valueOf(n)) > 0) {
          return Z.valueOf(count);
        }
        if (Z.valueOf(n).mod(l).isZero()) {
          ++count;
        }
      }
    });
  }
}
