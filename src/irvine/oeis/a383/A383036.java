package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383036 The determinant of the matrix representing a totally anti-symmetric quasigroup of order 2*n+1.
 * @author Gregory Morse
 */
public class A383036 extends LambdaSequence {

  /** Construct the sequence. */
  public A383036() {
    super(0, n -> Z.TWO.multiply(n).add(1).pow(Z.TWO.multiply(n)).multiply(n));
  }
}
