package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304092 Number of Lucas numbers (A000032: 2, 1, 3, 4, 7, 11, ...) dividing n.
 * @author Gregory Morse
 */
public class A304092 extends LambdaSequence {

  /** Construct the sequence. */
  public A304092() {
    super(1, n -> {
      long count = 0;
      for (int k = 0; ; ++k) {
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
