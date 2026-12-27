package irvine.oeis.a046;

import irvine.oeis.a099.A099591;

/**
 * A046048 Numbers that are the sum of 17 but no fewer nonzero fourth powers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046048 extends A099591 {

  /** Construct the sequence. */
  public A046048() {
    super(k -> k == 17);
  }
}
