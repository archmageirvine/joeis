package irvine.oeis.a361;

import irvine.oeis.LambdaSequence;

/**
 * A361238 Number of nonequivalent noncrossing 4-gonal cacti with n polygons up to rotation.
 * @author Gregory Morse
 */
public class A361238 extends LambdaSequence {

  /** Construct the sequence. */
  public A361238() {
    super(0, n -> A361236.rotations(n, 4));
  }
}
