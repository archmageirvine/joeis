package irvine.oeis.a364;

import irvine.oeis.LambdaSequence;

/**
 * A364227 a(n) is the number of n X n nonsingular matrices using all the first n^2 prime numbers.
 * @author Georg Fischer
 */
public class A364227 extends LambdaSequence {

  /** Construct the sequence. */
  public A364227() {
    super(1, n -> A364226.row(Math.toIntExact(n))[n.intValue() - 1]);
  }
}
