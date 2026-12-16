package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188236 T(n,k)=Number of nondecreasing arrangements of n numbers in -(n+k-2)..(n+k-2) with sum zero and not more than two numbers equal.
 * @author Gregory Morse
 */
public class A188236 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188236() {
    super(Rule.TWICE);
  }
}
