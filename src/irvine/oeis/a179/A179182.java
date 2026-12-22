package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A179182 Natural numbers n such that n+1 or 2n+1 is prime.
 * @author Gregory Morse
 */
public class A179182 extends FilterSequence {

  /** Construct the sequence. */
  public A179182() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(1).isProbablePrime() || n.multiply(2).add(1).isProbablePrime());
  }
}
