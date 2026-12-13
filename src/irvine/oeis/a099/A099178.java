package irvine.oeis.a099;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A099178 Numbers which are the sum of two positive cubes and divisible by 17.
 * @author Gregory Morse
 */
public class A099178 extends FilterSequence {

  /** Construct the sequence. */
  public A099178() {
    super(1, new A003325(), k -> k.mod(17) == 0);
  }
}
