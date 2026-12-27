package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A122138 Indices k such that A122136(k) is a prime.
 * @author Gregory Morse
 */
public class A122138 extends FilterSequence {

  /** Construct the sequence. */
  public A122138() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Integers.SINGLETON.sum(1, n.longValueExact(), k -> Functions.PRIME.z(k).square()),
        Integers.SINGLETON.product(1, n.longValueExact(),
        k -> Functions.PRIME.z(k))).num().isProbablePrime());
  }
}
