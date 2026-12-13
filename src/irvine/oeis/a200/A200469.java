package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;

/**
 * A200469 T(n,k)=Number of 0..k arrays x(0..n-1) of n elements with each no smaller than the sum of its four previous neighbors modulo (k+1).
 * @author Gregory Morse
 */
public class A200469 extends ModularWindowArray {

  /** Construct the sequence. */
  public A200469() {
    super(4);
  }
}
