package irvine.oeis.a135;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A135545 a(n) = the largest proper divisor k of n where (k-1) and/or (k+1) divides (n+1).
 * @author Gregory Morse
 */
public class A135545 extends LambdaSequence {

  /** Construct the sequence. */
  public A135545() {
    super(3, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = d.length - 2; k > 0; --k) {
        final long v = d[k].longValue();
        if ((n + 1) % (v - 1) == 0 || (n + 1) % (v + 1) == 0) {
          return d[k];
        }
      }
      return Z.ONE;
    });
  }
}
