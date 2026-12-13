package irvine.oeis.a094;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A094447 Numbers which are the sum of two positive cubes and divisible by 13.
 * @author Gregory Morse
 */
public class A094447 extends FilterSequence {

  /** Construct the sequence. */
  public A094447() {
    super(1, new A003325(), k -> k.mod(13) == 0);
  }
}
