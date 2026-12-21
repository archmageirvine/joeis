package irvine.oeis.a361;

import irvine.oeis.LambdaSequence;

/**
 * A361240 Number of nonequivalent noncrossing triangular cacti with n triangles up to rotation and reflection.
 * @author Gregory Morse
 */
public class A361240 extends LambdaSequence {

  /** Construct the sequence. */
  public A361240() {
    super(0, n -> A361239.dihedral(n, 3));
  }
}
