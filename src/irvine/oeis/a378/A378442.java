package irvine.oeis.a378;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378442 Characteristic function of stable numbers: a(n) = 1 if the distinct prime indices of n are pairwise indivisible, otherwise 0.
 * @author Gregory Morse
 */
public class A378442 extends LambdaSequence {

  /** Construct the sequence. */
  public A378442() {
    super(1, n -> new PrimeIndexPartition(Z.valueOf(n)).pairs(PrimeIndexPartition.Relation.INDIVISIBLE, true, false) ? Z.ONE : Z.ZERO);
  }
}
