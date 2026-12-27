package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A098561 Numbers k such that the sum of the squares of the first k primes is prime.
 * @author Gregory Morse
 */
public class A098561 extends FilterSequence {

  /** Construct the sequence. */
  public A098561() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Integers.SINGLETON.sum(1, n.longValueExact(), i -> Functions.PRIME.z(i).square()).isProbablePrime());
  }
}
