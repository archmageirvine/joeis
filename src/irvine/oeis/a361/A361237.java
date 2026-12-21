package irvine.oeis.a361;

import irvine.oeis.LambdaSequence;

/**
 * A361237 Number of nonequivalent noncrossing triangular cacti with n triangles up to rotation.
 * @author Gregory Morse
 */
public class A361237 extends LambdaSequence {

  /** Construct the sequence. */
  public A361237() {
    super(0, n -> A361236.rotations(n, 3));
  }
}
