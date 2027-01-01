package irvine.oeis.a168;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A168655 Number of compositions such that the number of parts is divisible by the first part.
 * @author Gregory Morse
 */
public class A168655 extends LambdaSequence {

  /** Construct the sequence. */
  public A168655() {
    super(1, n -> Integers.SINGLETON.sum(1, n, k -> Integers.SINGLETON.sum(k == 1 ? 2 : 1, (n + 1) / k - 1, j -> Binomial.binomial(n - k - 1, j * k - 2))).add(n == 1 ? 1 : 0));
  }
}
