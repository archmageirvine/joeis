package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A371920 Abundant numbers whose abundance is also an abundant number.
 * @author Gregory Morse
 */
public class A371920 extends FilterSequence {

  /** Construct the sequence. */
  public A371920() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA.z(1, n).subtract(n.multiply(2))
        .compareTo(Z.valueOf(0)) > 0) && (Functions.SIGMA.z(1, Functions.SIGMA.z(1, n).subtract(n
        .multiply(2))).subtract(Functions.SIGMA.z(1, n).subtract(n.multiply(2)).multiply(2))
        .compareTo(Z.valueOf(0)) > 0));
  }
}
