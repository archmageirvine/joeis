package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A350247 Positive integers k such that the concatenation of k and 11 is the lesser of a pair of twin primes (i.e., a term of A001359).
 * @author Gregory Morse
 */
public class A350247 extends FilterSequence {

  /** Construct the sequence. */
  public A350247() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(3).add(3)), n ->
      n.multiply(100).add(11).isProbablePrime() && n.multiply(100).add(13).isProbablePrime());
  }
}
