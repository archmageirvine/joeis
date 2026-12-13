package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;

/**
 * A199832 T(n,k)=Number of -k..k arrays x(0..n+1) of n+2 elements with zero sum and no two neighbors summing to zero.
 * @author Gregory Morse
 */
public class A199832 extends AdjacentSumWords {

  /** Construct the sequence. */
  public A199832() {
    super(false);
  }
}
