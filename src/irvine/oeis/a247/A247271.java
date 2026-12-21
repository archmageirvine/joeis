package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A247271 Numbers n such that n^2+1 and 2*n^2+1 are both prime numbers.
 * @author Gregory Morse
 */
public class A247271 extends FilterSequence {

  /** Construct the sequence. */
  public A247271() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(2).add(1).isProbablePrime() && n.pow(2).multiply(2).add(1).isProbablePrime());
  }
}
