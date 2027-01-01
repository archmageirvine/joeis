package irvine.oeis.a126;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126800 Smallest divisor of n which is greater than largest divisor d of n such that each integer from 1 to d is also a divisor of n.
 * @author Gregory Morse
 */
public class A126800 extends LambdaSequence {

  /** Construct the sequence. */
  public A126800() {
    super(3, n -> {
      long k = 1;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        if (d.longValue() != k++) {
          return d;
        }
      }
      throw new IllegalStateException();
    });
  }
}
