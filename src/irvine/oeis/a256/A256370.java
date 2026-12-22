package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A256370 Positive integers n such that n^4 + (n+1)^4 + (n+2)^4 + (n+3)^4 + (n+4)^4 is prime.
 * @author Gregory Morse
 */
public class A256370 extends FilterSequence {

  /** Construct the sequence. */
  public A256370() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(5).multiply(n.multiply(n.multiply(n.add(8)).add(36)).add(80)).add(354).isProbablePrime());
  }
}
