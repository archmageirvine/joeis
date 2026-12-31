package irvine.oeis.a403;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403772 allocated for Gus Wiseman.
 * @author Gregory Morse
 */
public class A403772 extends LambdaSequence {

  /** Construct the sequence. */
  public A403772() {
    super(0, n -> IntegerPartition.count(n.intValue(), p -> IntegerPartition.multiplicity(p).compareTo(Z.valueOf(n)) >= 0));
  }
}
