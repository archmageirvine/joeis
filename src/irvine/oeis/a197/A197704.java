package irvine.oeis.a197;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A197704 Integers divisible by their generalized weight.
 * @author Gregory Morse
 */
public class A197704 extends FilterSequence {

  /** Construct the sequence. */
  public A197704() {
    super(1, new A000027(), k -> k.mod(4L * k.bitLength() - k.bitCount()) == 0);
  }
}
