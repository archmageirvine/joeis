package irvine.oeis.a361;

import irvine.oeis.LambdaSequence;

/**
 * A361241 Number of nonequivalent noncrossing 4-gonal cacti with n polygons up to rotation and reflection.
 * @author Gregory Morse
 */
public class A361241 extends LambdaSequence {

  /** Construct the sequence. */
  public A361241() {
    super(0, n -> A361239.dihedral(n, 4));
  }
}
