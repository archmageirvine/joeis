package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a137.A137750;

/**
 * A223487 Number of missing residues in Lucas sequence mod n.
 * @author Gregory Morse
 */
public class A223487 extends LambdaSequence {

  /** Construct the sequence. */
  public A223487() {
    super(1, n -> Z.valueOf(n - A137750.residues(Math.toIntExact(n), 2).cardinality()));
  }
}
