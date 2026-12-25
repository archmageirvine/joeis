package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A364377 The number of trailing 0's in the representation of n in Jacobsthal greedy base (A265747).
 * @author Gregory Morse
 */
public class A364377 extends LambdaSequence {

  /** Construct the sequence. */
  public A364377() {
    super(1, n -> Z.valueOf(JacobsthalRepresentations.trailingZeros(Z.valueOf(n))));
  }
}
