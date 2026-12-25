package irvine.oeis.a371;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A371290 Numbers whose product of binary indices is a prime power.
 * @author Gregory Morse
 */
public class A371290 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A371290() {
    super(1, Type.PRIME_POWER_PRODUCT, false);
  }
}
