package irvine.oeis.a175;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175132 Integers k such that the k-th triangular number is the sum of 2 consecutive primes.
 * @author Gregory Morse
 */
public class A175132 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175132() {
    super(1, new FilterSequence(new A001043(), FilterSequence.TRIANGULAR), t -> t.multiply(8).add(1).sqrt().divide2());
  }
}
