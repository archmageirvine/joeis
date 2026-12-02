package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FixedPartPartition;
import irvine.oeis.LambdaSequence;

/**
 * A347660 Number of partitions of n into at most 5 powers of 2.
 * @author Gregory Morse
 */
public class A347660 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347660() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(2).pow(n)), 5, false, true);
  }
}
