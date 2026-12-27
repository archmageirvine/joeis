package irvine.oeis.a046;

import irvine.oeis.a099.A099591;

/**
 * A046049 Sum of 18 but no fewer nonzero fourth powers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046049 extends A099591 {

  /** Construct the sequence. */
  public A046049() {
    super(k -> k == 18);
  }
}
