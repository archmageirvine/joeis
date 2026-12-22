package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A101444 Numbers k such that (9973*k + 10007) is a prime.
 * @author Gregory Morse
 */
public class A101444 extends FilterSequence {

  /** Construct the sequence. */
  public A101444() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.multiply(9973).add(10007).isProbablePrime());
  }
}
