package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278538 a(n) = index of the row where n is located in array A278505.
 * @author Gregory Morse
 */
public class A278538 extends LambdaSequence {

  /** Construct the sequence. */
  public A278538() {
    super(1, n -> Z.valueOf(A278528.position(n)[0]));
  }
}
