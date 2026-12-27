package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A254867 Numbers n such that prime(n) + n and prime(n) + n^2 are prime.
 * @author Gregory Morse
 */
public class A254867 extends FilterSequence {

  /** Construct the sequence. */
  public A254867() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).add(n).isProbablePrime() && Functions.PRIME.z(n).add(n
        .square()).isProbablePrime());
  }
}
