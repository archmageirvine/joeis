package irvine.oeis.a192;

import irvine.oeis.ZeroSumRowEnergySequence;

/**
 * A192712 Number of 11X2 integer matrices with each row summing to zero, row elements in nondecreasing order, rows in lexicographically nondecreasing order, and the sum of squares of the elements &lt;= 2*n^2 (number of collections of 11 zero-sum 2-vectors with total modulus squared not more than 2*n^2, ignoring vector and component permutations).
 * @author Gregory Morse
 */
public class A192712 extends ZeroSumRowEnergySequence {

  /** Construct the sequence. */
  public A192712() {
    super(11, 2);
  }
}
