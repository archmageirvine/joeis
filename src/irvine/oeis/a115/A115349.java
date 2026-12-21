package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115349 Numbers k such that (4*k^5 + 1) is prime.
 * @author Gregory Morse
 */
public class A115349 extends FilterSequence {

  /** Construct the sequence. */
  public A115349() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.pow(5).multiply(4).add(1).isProbablePrime());
  }
}
