package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327832 The practical component of n: the largest divisor of n which is a practical number (A005153).
 * @author Gregory Morse
 */
public class A327832 extends LambdaSequence {

  /** Construct the sequence. */
  public A327832() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = d.length - 1; k > 0; --k) {
        if (Predicates.PRACTICAL.is(d[k])) {
          return d[k];
        }
      }
      return Z.ONE;
    });
  }
}
