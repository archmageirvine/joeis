package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292771 If sigma(n)-phi(n) is even then (sigma(n)-phi(n))/2 otherwise -1.
 * @author Gregory Morse
 */
public class A292771 extends LambdaSequence {

  /** Construct the sequence. */
  public A292771() {
    super(1, n -> {
      final Z diff = Functions.SIGMA1.z(n).subtract(Functions.PHI.z(n));
      return diff.isEven() ? diff.divide2() : Z.NEG_ONE;
    });
  }
}
