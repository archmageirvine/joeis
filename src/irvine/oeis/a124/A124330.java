package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124330 a(n)= ((d(n) mod phi(n)) +1)th positive integer which is coprime to n, where phi(n) is number of positive integers which are &lt;= n and are coprime to n and d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A124330 extends LambdaSequence {

  /** Construct the sequence. */
  public A124330() {
    super(1, n -> {
      long index = (Functions.SIGMA0.l(n)) % Functions.PHI.l(n);
      for (long j = 1; ; ++j) {
        if (Functions.GCD.l(n, j) == 1 && index-- == 0) {
          return Z.valueOf(j);
        }
      }
    });
  }
}
