package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365540 Antidiagonal sums of A365539.
 * @author Gregory Morse
 */
public class A365540 extends LambdaSequence {

  /** Construct the sequence. */
  public A365540() {
    super(0, n ->
      Integers.SINGLETON.sum(1, n, m -> Integers.SINGLETON.sum(1, m, k -> Functions.SIGMA.z(0,
        Z.valueOf(k)).multiply(2).subtract(1))));
  }
}
