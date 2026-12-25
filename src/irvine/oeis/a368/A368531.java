package irvine.oeis.a368;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A368531 Numbers whose binary indices are all powers of 3, where a binary index of n (row n of A048793) is any position of a 1 in its reversed binary expansion.
 * @author Gregory Morse
 */
public class A368531 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A368531() {
    super(1, Type.POWER_OF_THREE, true);
  }
}
