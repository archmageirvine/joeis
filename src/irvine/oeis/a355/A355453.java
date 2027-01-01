package irvine.oeis.a355;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355453 a(n) = 1 if the third smallest divisor of n is not a prime, otherwise 0.
 * @author Gregory Morse
 */
public class A355453 extends LambdaSequence {

  /** Construct the sequence. */
  public A355453() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d.length > 2 && !d[2].isProbablePrime() ? Z.ONE : Z.ZERO;
    });
  }
}
