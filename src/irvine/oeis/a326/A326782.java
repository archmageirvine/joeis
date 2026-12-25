package irvine.oeis.a326;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A326782 Numbers whose binary indices are prime numbers.
 * @author Gregory Morse
 */
public class A326782 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A326782() {
    super(1, Type.PRIME, true);
  }
}
