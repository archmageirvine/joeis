package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FixedPartPartition;
import irvine.oeis.LambdaSequence;

/**
 * A347658 Number of partitions of n into at most 3 powers of 2.
 * @author Gregory Morse
 */
public class A347658 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347658() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(2).pow(n)), 3, false, true);
  }
}
