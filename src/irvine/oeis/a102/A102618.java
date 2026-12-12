package irvine.oeis.a102;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A102618 Numbers which are the sum of two positive cubes and divisible by 37.
 * @author Gregory Morse
 */
public class A102618 extends FilterSequence {

  /** Construct the sequence. */
  public A102618() {
    super(1, new A003325(), k -> k.mod(37) == 0);
  }
}
