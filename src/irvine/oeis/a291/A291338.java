package irvine.oeis.a291;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A291338 Number of n X n X n triangular binary arrays symmetric under rotations of 120 degrees.
 * @author Gregory Morse
 */
public class A291338 extends LambdaSequence {

  /** Construct the sequence. */
  public A291338() {
    super(1, n -> Z.TWO.pow(new Q(Z.valueOf(n).add(1).multiply(n), 6).ceiling()));
  }
}
