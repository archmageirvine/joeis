package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A163294 a(n) = 2 + Sum_{x=n..prime(n)} (-x*(-1)^x).
 * @author Gregory Morse
 */
public class A163294 extends LambdaSequence {

  /** Construct the sequence. */
  public A163294() {
    super(1, n ->
      Integers.SINGLETON.sum(n, Functions.PRIME.z(n).longValueExact(), k -> Z.valueOf(-1)
        .pow(Z.valueOf(k).add(1)).multiply(k)).add(2));
  }
}
