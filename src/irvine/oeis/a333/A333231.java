package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A333231 Positions of weak descents in the sequence of differences between primes.
 * @author Gregory Morse
 */
public class A333231 extends FilterSequence {

  /** Construct the sequence. */
  public A333231() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n.add(1)).subtract(Functions.PRIME.z(n)).compareTo(Functions.PRIME.z(n.add(2))
        .subtract(Functions.PRIME.z(n.add(1)))) >= 0);
  }
}
