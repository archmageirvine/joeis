package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;

/**
 * A200251 T(n,k)=Number of 0..k arrays x(0..n-1) of n elements with each no smaller than the sum of its previous elements modulo (k+1).
 * @author Gregory Morse
 */
public class A200251 extends ModularWindowArray {

  /** Construct the sequence. */
  public A200251() {
    super(0);
  }
}
