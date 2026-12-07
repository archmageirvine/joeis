package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FixedPartPartition;
import irvine.oeis.LambdaSequence;

/**
 * A347661 Number of partitions of n into at most 6 powers of 2.
 * @author Gregory Morse
 */
public class A347661 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347661() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(2).pow(n)), 6, false, true);
  }
}
