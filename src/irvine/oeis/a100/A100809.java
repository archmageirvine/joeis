package irvine.oeis.a100;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000404;

/**
 * A100809 Numbers that are a sum of two positive squares and not divisible by 13.
 * @author Gregory Morse
 */
public class A100809 extends FilterSequence {

  /** Construct the sequence. */
  public A100809() {
    super(1, new A000404(), k -> k.mod(13) != 0);
  }
}
