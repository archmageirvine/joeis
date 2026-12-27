package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129902 Smallest multiple of n having exactly twice as many divisors as n.
 * @author Gregory Morse
 */
public class A129902 extends LambdaSequence {

  /** Construct the sequence. */
  public A129902() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (Functions.SIGMA0.l(m) != 2 * Functions.SIGMA0.l(n)) {
        m = m.add(n);
      }
      return m;
    });
  }
}
