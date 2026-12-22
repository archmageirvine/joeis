package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A248554 Numbers k such that the sum of the digital roots of the first k primes is also prime; increasingly sorted.
 * @author Gregory Morse
 */
public class A248554 extends FilterSequence {

  /** Construct the sequence. */
  public A248554() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Integers.SINGLETON.sum(1, n.longValueExact(), i -> Functions.PRIME.z(i)
        .mod(Z.valueOf(9))).isProbablePrime());
  }
}
