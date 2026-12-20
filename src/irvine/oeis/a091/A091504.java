package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.RealDiagonalizableMatrices;

/**
 * A091504 Number of n X n matrices with entries {0,1} that are diagonalizable over the real numbers.
 * @author Gregory Morse
 */
public class A091504 extends RealDiagonalizableMatrices {

  /** Construct the sequence. */
  public A091504() {
    super(Z.ZERO, Z.ONE);
  }
}
