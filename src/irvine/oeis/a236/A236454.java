package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236454 Smallest number not dividing n^2.
 * @author Gregory Morse
 */
public class A236454 extends LambdaSequence {

  /** Construct the sequence. */
  public A236454() {
    super(1, n -> {
      final Z square = Z.valueOf(n).square();
      long k = 2;
      while (square.mod(k) == 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
