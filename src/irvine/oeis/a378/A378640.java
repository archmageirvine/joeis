package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378640 Smallest m such that phi(m) does not divide n, where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A378640 extends LambdaSequence {

  /** Construct the sequence. */
  public A378640() {
    super(1, n -> {
      long k = 1;
      while (n % Functions.PHI.l(k) == 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
