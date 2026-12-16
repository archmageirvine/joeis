package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188002 T(n,k)=Number of nondecreasing arrangements of n numbers x(i) in -(n+k-2)..(n+k-2) with the sum of sign(x(i))*x(i)^2 zero.
 * @author Gregory Morse
 */
public class A188002 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188002() {
    super(Rule.SIGNED_SQUARES);
  }
}
