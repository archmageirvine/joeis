package irvine.oeis.a100;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A100331 Positive integers n such that n^6 + n^5 + n^4 + n^3 + n^2 + n - 1 is prime.
 * @author Gregory Morse
 */
public class A100331 extends FilterSequence {

  /** Construct the sequence. */
  public A100331() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Integers.SINGLETON.sum(1, 6, i -> n.pow(i)).subtract(1).isProbablePrime());
  }
}
