package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383401 Index of the largest odd divisor in the list of divisors of n.
 * @author Gregory Morse
 */
public class A383401 extends LambdaSequence {

  /** Construct the sequence. */
  public A383401() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      int k = d.length;
      while (d[k - 1].isEven()) {
        --k;
      }
      return Z.valueOf(k);
    });
  }
}
