package irvine.oeis.a208;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A208548 a(n) = floor((4/3)*(2+prime(n)) - prime(n+1)).
 * @author Gregory Morse
 */
public class A208548 extends LambdaSequence {

  /** Construct the sequence. */
  public A208548() {
    super(1, n ->
      new Q(4, 3).multiply(Functions.PRIME.z(n).add(2)).subtract(Functions.PRIME.z(Z.valueOf(n)
        .add(1))).floor());
  }
}
