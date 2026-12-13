package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200430 T(n,k)=Number of -k..k arrays x(0..n+2) of n+3 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Gregory Morse
 */
public class A200430 extends AdjacentSumWords {

  /** Construct the sequence. */
  public A200430() {
    super(true);
  }
}
