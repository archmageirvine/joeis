package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FixedPartPartition;
import irvine.oeis.LambdaSequence;

/**
 * A347659 Number of partitions of n into at most 4 powers of 2.
 * @author Gregory Morse
 */
public class A347659 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347659() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(2).pow(n)), 4, false, true);
  }
}
