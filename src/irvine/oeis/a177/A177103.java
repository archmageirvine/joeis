package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A177103 Numbers k &gt;= 0 such that 2*3^k - 1 is not prime.
 * @author Gregory Morse
 */
public class A177103 extends FilterSequence {

  /** Construct the sequence. */
  public A177103() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> !Z.valueOf(3).pow(n).multiply(2).subtract(1).isProbablePrime());
  }
}
