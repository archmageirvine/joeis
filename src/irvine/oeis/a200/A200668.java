package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;

/**
 * A200668 T(n,k)=Number of 0..k arrays x(0..n-1) of n elements with each no smaller than the sum of its three previous neighbors modulo (k+1).
 * @author Gregory Morse
 */
public class A200668 extends ModularWindowArray {

  /** Construct the sequence. */
  public A200668() {
    super(3);
  }
}
