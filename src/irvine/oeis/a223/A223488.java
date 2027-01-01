package irvine.oeis.a223;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a137.A137750;

/**
 * A223488 Number of distinct residues in the Lucas sequence mod the n-th prime.
 * @author Gregory Morse
 */
public class A223488 extends LambdaSequence {

  /** Construct the sequence. */
  public A223488() {
    super(1, n -> Z.valueOf(A137750.residues(Functions.PRIME.i(n), 2).cardinality()));
  }
}
