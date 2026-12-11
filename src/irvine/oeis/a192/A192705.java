package irvine.oeis.a192;

import irvine.oeis.ZeroSumRowEnergySequence;

/**
 * A192705 Number of 5X2 integer matrices with each row summing to zero, row elements in nondecreasing order, rows in lexicographically nondecreasing order, and the sum of squares of the elements &lt;= 2*n^2 (number of collections of 5 zero-sum 2-vectors with total modulus squared not more than 2*n^2, ignoring vector and component permutations).
 * @author Gregory Morse
 */
public class A192705 extends ZeroSumRowEnergySequence {

  /** Construct the sequence. */
  public A192705() {
    super(5, 2);
  }
}
