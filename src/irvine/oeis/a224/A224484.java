package irvine.oeis.a224;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A224484 Numbers which are the sum of two positive cubes and divisible by 3.
 * @author Gregory Morse
 */
public class A224484 extends FilterSequence {

  /** Construct the sequence. */
  public A224484() {
    super(1, new A003325(), k -> k.mod(3) == 0);
  }
}
