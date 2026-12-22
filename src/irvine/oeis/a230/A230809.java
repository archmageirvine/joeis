package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A230809 Primes p of the form 60*n + 59 such that 2*p + 1 is also prime.
 * @author Gregory Morse
 */
public class A230809 extends FilterSequence {

  /** Construct the sequence. */
  public A230809() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(60).add(59)), n -> n.isProbablePrime() && n.multiply(2).add(1).isProbablePrime());
  }
}
