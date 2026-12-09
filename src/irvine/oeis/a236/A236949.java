package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236949 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236949 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236949() {
    super(4, false, 0, 0, 0, 1);
  }
}
