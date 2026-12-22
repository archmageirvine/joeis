package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A153763 Numbers k &gt;= 0 such that 8*k+9 is not prime.
 * @author Gregory Morse
 */
public class A153763 extends FilterSequence {

  /** Construct the sequence. */
  public A153763() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> !n.multiply(8).add(9).isProbablePrime());
  }
}
