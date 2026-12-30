package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278539 a(n) = index of the column where n is located in array A278505.
 * @author Gregory Morse
 */
public class A278539 extends LambdaSequence {

  /** Construct the sequence. */
  public A278539() {
    super(1, n -> Z.valueOf(A278528.position(n)[1]));
  }
}
