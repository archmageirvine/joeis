package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.PartSizePartitionSubsequence;

/**
 * A290248 Number of partitions of the n-th Lucas number into Lucas parts (beginning with 1) (A000204).
 * @author Gregory Morse
 */
public class A290248 extends PartSizePartitionSubsequence {
  /** Construct the sequence. */
  public A290248() {
    super(1, new LambdaSequence(1, n -> Functions.LUCAS.z(n)), new LambdaSequence(1, n -> Functions.LUCAS.z(n)));
  }
}
