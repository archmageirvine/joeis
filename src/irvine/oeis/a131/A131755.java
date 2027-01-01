package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A131755 a(n) = floor of the average of distances between consecutive positive divisors of n. Also, a(n) = floor((n-1)/(d(n)-1)), where d(n) = A000005(n).
 * @author Gregory Morse
 */
public class A131755 extends LambdaSequence {

  /** Construct the sequence. */
  public A131755() {
    super(2, n -> Z.valueOf((n - 1) / (Functions.SIGMA0.l(n) - 1)));
  }
}
