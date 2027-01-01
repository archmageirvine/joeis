package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124218 a(n) is the m-th positive integer which is coprime to n, where phi(n) is number of positive integers which are &lt;= n and are coprime to n, d(n) is the number of positive divisors of n and m = phi(n) if phi(n)|d(n), else m = d(n) mod phi(n).
 * @author Gregory Morse
 */
public class A124218 extends LambdaSequence {

  /** Construct the sequence. */
  public A124218() {
    super(1, n -> {
      long index = (Functions.SIGMA0.l(n) - 1) % Functions.PHI.l(n);
      for (long j = 1; ; ++j) {
        if (Functions.GCD.l(n, j) == 1 && index-- == 0) {
          return Z.valueOf(j);
        }
      }
    });
  }
}
