package irvine.oeis.a101;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A101806 Numbers which are the sum of two positive cubes and divisible by 23.
 * @author Gregory Morse
 */
public class A101806 extends FilterSequence {

  /** Construct the sequence. */
  public A101806() {
    super(1, new A003325(), k -> k.mod(23) == 0);
  }
}
