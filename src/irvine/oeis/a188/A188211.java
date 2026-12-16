package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188211 T(n,k)=Number of nondecreasing arrangements of n numbers in -(n+k-2)..(n+k-2) with sum zero.
 * @author Gregory Morse
 */
public class A188211 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188211() {
    super(Rule.ORDINARY);
  }
}
