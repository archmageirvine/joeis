package irvine.oeis.a207;

import irvine.oeis.ModularWindowArray;

/**
 * A207100 T(n,k)=Number of 0..k arrays x(0..n-1) of n elements with each no smaller than the sum of its two previous neighbors modulo (k+1).
 * @author Gregory Morse
 */
public class A207100 extends ModularWindowArray {

  /** Construct the sequence. */
  public A207100() {
    super(2);
  }
}
