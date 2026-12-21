package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A344640 Antidiagonal sums of A344639.
 * @author Gregory Morse
 */
public class A344640 extends LambdaSequence {

  /** Construct the sequence. */
  public A344640() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Integers.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).longValueExact(), m -> Functions.STIRLING1.z(Z.valueOf(n).subtract(k),
        Z.valueOf(m)).abs().multiply(Z.valueOf(m).add(1).pow(k)))));
  }
}
