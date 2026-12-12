package irvine.oeis.a224;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A224483 Numbers which are the sum of two positive cubes and divisible by 29.
 * @author Gregory Morse
 */
public class A224483 extends FilterSequence {

  /** Construct the sequence. */
  public A224483() {
    super(1, new A003325(), k -> k.mod(29) == 0);
  }
}
