package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171762 a(n) = Sum_{k=n^2+1..(n+1)^2-1} tau(k).
 * @author Gregory Morse
 */
public class A171762 extends LambdaSequence {

  /** Construct the sequence. */
  public A171762() {
    super(1, n ->
      Integers.SINGLETON.sum(Z.valueOf(n).square().add(1).longValueExact(), Z.valueOf(n).add(1).square()
        .subtract(1).longValueExact(), k -> Functions.SIGMA0.z(k)));
  }
}
