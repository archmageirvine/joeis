package irvine.oeis.a355;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355454 a(n) = 1 if the fourth smallest divisor of n is a square, otherwise 0.
 * @author Gregory Morse
 */
public class A355454 extends LambdaSequence {

  /** Construct the sequence. */
  public A355454() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d.length > 3 && d[3].isSquare() ? Z.ONE : Z.ZERO;
    });
  }
}
