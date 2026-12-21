package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A191568 Numbers k such that k*(k+1)^k+1 is prime.
 * @author Gregory Morse
 */
public class A191568 extends FilterSequence {

  /** Construct the sequence. */
  public A191568() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(n.add(1).pow(n)).add(1).isProbablePrime());
  }
}
