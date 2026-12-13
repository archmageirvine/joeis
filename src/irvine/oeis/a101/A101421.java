package irvine.oeis.a101;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A101421 Numbers which are the sum of two positive cubes and divisible by 7.
 * @author Gregory Morse
 */
public class A101421 extends FilterSequence {

  /** Construct the sequence. */
  public A101421() {
    super(1, new A003325(), k -> k.mod(7) == 0);
  }
}
