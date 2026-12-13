package irvine.oeis.a102;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A102658 Numbers which are the sum of two positive cubes and divisible by 31.
 * @author Gregory Morse
 */
public class A102658 extends FilterSequence {

  /** Construct the sequence. */
  public A102658() {
    super(1, new A003325(), k -> k.mod(31) == 0);
  }
}
