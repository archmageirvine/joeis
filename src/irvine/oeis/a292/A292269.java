package irvine.oeis.a292;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292269 If n is 1 or a prime, then a(n) = 1, otherwise a(n) = the third smallest divisor of n.
 * @author Gregory Morse
 */
public class A292269 extends LambdaSequence {

  /** Construct the sequence. */
  public A292269() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d.length < 3 ? Z.ONE : d[2];
    });
  }
}
