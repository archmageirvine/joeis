package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a269.A269158;

/**
 * A268816 Row 6 of A269158.
 * @author Gregory Morse
 */
public class A268816 extends LambdaSequence {

  /** Construct the sequence. */
  public A268816() {
    super(1, n -> Z.valueOf(A269158.f(6, 2 * n - 1)));
  }
}
