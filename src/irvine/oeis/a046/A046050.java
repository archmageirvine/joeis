package irvine.oeis.a046;

import irvine.oeis.a099.A099591;

/**
 * A046050 Sum of 19 but no fewer nonzero fourth powers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046050 extends A099591 {

  /** Construct the sequence. */
  public A046050() {
    super(k -> k == 19);
  }
}
