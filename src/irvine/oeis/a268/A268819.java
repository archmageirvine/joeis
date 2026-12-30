package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a269.A269158;

/**
 * A268819 Column 32769 of array A269158: a(n) = F(n,65537), function F as defined in A269158.
 * @author Gregory Morse
 */
public class A268819 extends LambdaSequence {

  /** Construct the sequence. */
  public A268819() {
    super(1, n -> Z.valueOf(A269158.f(n, 65537)));
  }
}
