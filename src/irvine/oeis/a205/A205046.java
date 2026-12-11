package irvine.oeis.a205;

import irvine.oeis.ConstantPermanentArray;

/**
 * A205046 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A205046 extends ConstantPermanentArray {

  /** Construct the sequence. */
  public A205046() {
    super(1, 2, 2, 7);
  }
}
