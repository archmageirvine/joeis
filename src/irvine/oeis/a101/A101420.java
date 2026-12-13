package irvine.oeis.a101;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A101420 Numbers which are the sum of two positive cubes and not divisible by 13.
 * @author Gregory Morse
 */
public class A101420 extends FilterSequence {

  /** Construct the sequence. */
  public A101420() {
    super(1, new A003325(), k -> k.mod(13) != 0);
  }
}
