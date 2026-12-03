package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346306 Position in A076478 of the binary complement of the n-th word in A076478.
 * @author Gregory Morse
 */
public class A346306 extends LambdaSequence {

  /** Construct the sequence. */
  public A346306() {
    super(1, n -> Z.THREE.shiftLeft(Z.valueOf(n).add(1).bitLength() - 1).subtract(n).subtract(3));
  }
}
