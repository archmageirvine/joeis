package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278537 a(n) = index of the column where n is located in array A278511, a(1) = 0.
 * @author Gregory Morse
 */
public class A278537 extends LambdaSequence {

  /** Construct the sequence. */
  public A278537() {
    super(1, n -> Z.valueOf(A278528.position(n)[1] - ((n & 1) == 0 || n == 1 ? 1 : 0)));
  }
}
