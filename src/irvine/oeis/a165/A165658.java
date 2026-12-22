package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165658 Denominators of A002110 divided by A102647, starting from the second term of both.
 * @author Gregory Morse
 */
public class A165658 extends LambdaSequence {

  /** Construct the sequence. */
  public A165658() {
    super(1, n ->
      (Z.valueOf(n).compareTo(Z.ZERO) < 0) ? Z.ZERO : new Q(Integers.SINGLETON.product(1, n,
        i -> Functions.PRIME.z(i)), Integers.SINGLETON.product(1, n, i -> Functions.PRIME.z(Z.valueOf(n)
        .add(1)).mod(Functions.PRIME.z(i)))).den());
  }
}
