package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.RealDiagonalizableMatrices;

/**
 * A091503 Number of n X n matrices with entries {-1,1} that are diagonalizable over the real numbers.
 * @author Gregory Morse
 */
public class A091503 extends RealDiagonalizableMatrices {

  /** Construct the sequence. */
  public A091503() {
    super(Z.NEG_ONE, Z.ONE);
  }
}
