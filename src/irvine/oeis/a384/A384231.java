package irvine.oeis.a384;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384231 Index of the largest odd noncomposite divisor in the list of divisors of n.
 * @author Gregory Morse
 */
public class A384231 extends LambdaSequence {

  /** Construct the sequence. */
  public A384231() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = d.length - 1; k > 0; --k) {
        if (d[k].isOdd() && d[k].isProbablePrime()) {
          return Z.valueOf(k + 1);
        }
      }
      return Z.ONE;
    });
  }
}
