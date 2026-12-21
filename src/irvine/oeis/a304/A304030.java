package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304030 a(n) is the number of steps at which the Collatz ('3x+1') trajectory of n crosses its initial value, or -1 if the number of crossings is infinite.
 * @author Gregory Morse
 */
public class A304030 extends LambdaSequence {

  /** Construct the sequence. */
  public A304030() {
    super(1, n -> {
      final Z start = Z.valueOf(n);
      boolean above = (n & 1) != 0;
      long count = 0;
      for (Z k = Z.valueOf(n); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (!k.equals(start) && (k.compareTo(start) > 0) != above) {
          above = !above;
          ++count;
        }
      }
      return Z.valueOf(count + (above && n > 1 ? 1 : 0));
    });
  }
}
