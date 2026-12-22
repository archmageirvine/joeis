package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307773 Expansion of e.g.f. Sum_{k&gt;=1} prime(k)*log(1/(1 - x))^k/k!.
 * @author Gregory Morse
 */
public class A307773 extends LambdaSequence {

  /** Construct the sequence. */
  public A307773() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs()
        .multiply(Functions.PRIME.z(k))));
  }
}
