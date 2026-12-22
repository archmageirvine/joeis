package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A141780 Numbers n such that A120292(n) is prime.
 * @author Gregory Morse
 */
public class A141780 extends FilterSequence {

  /** Construct the sequence. */
  public A141780() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Z.valueOf(1).subtract(Integers.SINGLETON.sum(1, n.longValueExact(), k -> Functions.PRIME.z(k)
        .add(1))), Integers.SINGLETON.product(1, n.longValueExact(), k -> Functions.PRIME.z(k)
        .add(1))).abs().num().isProbablePrime());
  }
}
