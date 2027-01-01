package irvine.oeis.a133;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a131.A131038;

/**
 * A133829 a(n) = the largest "non-isolated divisor" of 2n. A positive divisor k of n is non-isolated if k-1 or k+1 also divides n.
 * @author Gregory Morse
 */
public class A133829 extends LambdaSequence {

  /** Construct the sequence. */
  public A133829() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(2 * n).divisorsSorted();
      for (int k = d.length - 1; k >= 0; --k) {
        if (!A131038.isIsolated(2 * n, d[k].longValue())) {
          return d[k];
        }
      }
      throw new IllegalStateException();
    });
  }
}
