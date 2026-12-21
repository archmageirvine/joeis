package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340976 a(n) = Sum_{1 &lt; k &lt; n} sigma(n) mod k, where sigma = A000203.
 * @author Gregory Morse
 */
public class A340976 extends LambdaSequence {

  /** Construct the sequence. */
  public A340976() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Z.valueOf(n).subtract(1).longValueExact(), k -> Functions.SIGMA.z(1,
        Z.valueOf(n)).mod(Z.valueOf(k))));
  }
}
