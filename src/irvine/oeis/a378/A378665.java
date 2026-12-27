package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378665 Greatest non-abundant divisor of n.
 * @author Gregory Morse
 */
public class A378665 extends LambdaSequence {

  protected A378665(final boolean strict) {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = d.length - 1; k > 0; --k) {
        if (Functions.SIGMA1.z(d[k]).compareTo(d[k].multiply2()) < (strict ? 0 : 1)) {
          return d[k];
        }
      }
      return Z.ONE;
    });
  }

  /** Construct the sequence. */
  public A378665() {
    this(false);
  }
}
