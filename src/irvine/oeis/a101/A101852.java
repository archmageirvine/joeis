package irvine.oeis.a101;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A101852 Numbers which are the sum of two positive cubes and divisible by 11.
 * @author Gregory Morse
 */
public class A101852 extends FilterSequence {

  /** Construct the sequence. */
  public A101852() {
    super(1, new A003325(), k -> k.mod(11) == 0);
  }
}
