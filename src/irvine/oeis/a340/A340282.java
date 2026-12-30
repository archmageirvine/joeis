package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340282 Number of partitions of n into 3 parts such that the largest part is relatively prime to at least one other part.
 * @author Gregory Morse
 */
public class A340282 extends LambdaSequence {

  /** Construct the sequence. */
  public A340282() {
    super(1, n -> Integers.SINGLETON.sum(1, n / 3, i -> Integers.SINGLETON.sum(i, (n - i) / 2,
      j -> Functions.GCD.l(n - i - j, i) == 1 || Functions.GCD.l(n - i - j, j) == 1 ? Z.ONE : Z.ZERO)));
  }
}
