package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A173903 Numbers k such that both (2^k+1)^2-2 and (2^k-1)^2-2 are prime.
 * @author Gregory Morse
 */
public class A173903 extends FilterSequence {

  /** Construct the sequence. */
  public A173903() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(2).pow(n).add(1).pow(2).subtract(2).isProbablePrime() && Z.valueOf(2).pow(n).subtract(1)
        .pow(2).subtract(2).isProbablePrime());
  }
}
