package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A277124 Numbers k such that (k+1)*prime(k) + k is a prime.
 * @author Gregory Morse
 */
public class A277124 extends FilterSequence {

  /** Construct the sequence. */
  public A277124() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(Functions.PRIME.z(n)).add(n).add(Functions.PRIME.z(n)).isProbablePrime());
  }
}
