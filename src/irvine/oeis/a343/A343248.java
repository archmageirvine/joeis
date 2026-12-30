package irvine.oeis.a343;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343248 Number of partitions of n into 3 parts such that no part divides n.
 * @author Gregory Morse
 */
public class A343248 extends LambdaSequence {

  /** Construct the sequence. */
  public A343248() {
    super(1, n -> Integers.SINGLETON.sum(1, n / 3, i -> Integers.SINGLETON.sum(i, (n - i) / 2,
      j -> n % i != 0 && n % j != 0 && n % (n - i - j) != 0 ? Z.ONE : Z.ZERO)));
  }
}
