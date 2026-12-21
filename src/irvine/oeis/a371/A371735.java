package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A371735 Maximal length of a set partition of the binary indices of n into blocks all having the same sum.
 * @author Gregory Morse
 */
public class A371735 extends LambdaSequence {

  /** Construct the sequence. */
  public A371735() {
    super(0, n -> Z.valueOf(EqualBlockSums.maximum(BinaryIndexRows.indices(Z.valueOf(n)))));
  }
}
