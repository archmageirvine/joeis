package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A004004 a(n) = (3^(2*n+1) - 8*n - 3)/16.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A004004 extends LambdaSequence {

  /** Construct the sequence. */
  public A004004() {
    super(0, n -> Z.THREE.pow(2 * n + 1).subtract(8 * n + 3).shiftRight(4));
  }
}
