package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.RealDiagonalizableMatrices;

/**
 * A091502 Number of n X n matrices with entries {-1,0,1} that are diagonalizable over the real numbers.
 * @author Georg Fischer
 */
public class A091502 extends RealDiagonalizableMatrices {

  /** Construct the sequence. */
  public A091502() {
    super(Z.NEG_ONE, Z.ZERO, Z.ONE);
  }
}
