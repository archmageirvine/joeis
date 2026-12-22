package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A115961 a(n)=least number having exactly n distinct prime factors, the largest of which is greater than or equal to sqrt(a(n)).
 * @author Gregory Morse
 */
public class A115961 extends LambdaSequence {

  /** Construct the sequence. */
  public A115961() {
    super(1, n ->
      Integers.SINGLETON.product(1, Z.valueOf(n).subtract(1).longValueExact(), j -> Functions.PRIME.z(j))
        .multiply(Functions.NEXT_PRIME.z(Integers.SINGLETON.product(1, Z.valueOf(n)
        .subtract(1).longValueExact(), j -> Functions.PRIME.z(j)))));
  }
}
