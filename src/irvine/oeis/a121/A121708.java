package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A121708 Numerator of Sum/Product of first n Fibonacci numbers A000045[n].
 * @author Gregory Morse
 */
public class A121708 extends LambdaSequence {

  /** Construct the sequence. */
  public A121708() {
    super(1, n ->
      new Q(Integers.SINGLETON.sum(1, n, k -> Functions.FIBONACCI.z(k)), Integers.SINGLETON.product(1, n,
        k -> Functions.FIBONACCI.z(k))).num());
  }
}
