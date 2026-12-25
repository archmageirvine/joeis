package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A360568 Number of divisors d of n such that n - d is not square.
 * @author Gregory Morse
 */
public class A360568 extends LambdaSequence {

  /** Construct the sequence. */
  public A360568() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> Z.valueOf(!(Z.valueOf(n).subtract(d).isSquare()) ? 1 : 0)));
  }
}
