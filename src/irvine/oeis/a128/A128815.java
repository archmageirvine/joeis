package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A128815 Numbers n such that n-th and (n+2)th triangular numbers sum up to a prime.
 * @author Gregory Morse
 */
public class A128815 extends FilterSequence {

  /** Construct the sequence. */
  public A128815() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(3).add(3).add(n.square()).isProbablePrime());
  }
}
