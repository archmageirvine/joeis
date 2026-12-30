package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343220 Number of unitary divisors d of n for which A003415(sigma(d)) &gt; d.
 * @author Gregory Morse
 */
public class A343220 extends LambdaSequence {

  /** Construct the sequence. */
  public A343220() {
    super(1, n -> {
      long count = 0;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisorsSorted()) {
        if (Functions.ARD.z(Functions.SIGMA1.z(d)).compareTo(d) > 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
