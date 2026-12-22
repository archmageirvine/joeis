package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A174213 Natural numbers n such that the concatenation n//1331 is a prime number.
 * @author Gregory Morse
 */
public class A174213 extends FilterSequence {

  /** Construct the sequence. */
  public A174213() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(Z.valueOf(10).pow(4)).add(1331).isProbablePrime());
  }
}
