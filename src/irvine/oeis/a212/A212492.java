package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A212492 Prime p such that p, p+10, p+12 are all primes.
 * @author Gregory Morse
 */
public class A212492 extends FilterSequence {

  /** Construct the sequence. */
  public A212492() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && n.add(10).isProbablePrime() && n.add(12).isProbablePrime());
  }
}
