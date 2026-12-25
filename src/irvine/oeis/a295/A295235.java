package irvine.oeis.a295;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A295235 Numbers k such that the positions of the ones in the binary representation of k are in arithmetic progression.
 * @author Gregory Morse
 */
public class A295235 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A295235() {
    super(1, Type.PROGRESSION, true);
  }
}
