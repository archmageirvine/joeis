package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A126897 Numbers k such that (2730*k)^12 + 488669 is prime.
 * @author Gregory Morse
 */
public class A126897 extends FilterSequence {

  /** Construct the sequence. */
  public A126897() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(2730).pow(12).add(488669).isProbablePrime());
  }
}
