package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188181 T(n,k) is the number of strictly increasing arrangements of n numbers in -(n+k-2)..(n+k-2) with sum zero.
 * @author Gregory Morse
 */
public class A188181 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188181() {
    super(Rule.DISTINCT);
  }
}
