package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373253 a(n) is -1, 0, or 1 such that a(n) == A003415(n) (mod 3), where A003415 is the arithmetic derivative.
 * @author Gregory Morse
 */
public class A373253 extends LambdaSequence {

  /** Construct the sequence. */
  public A373253() {
    super(0, n -> Z.valueOf((Functions.ARD.z(n).mod(3) + 1) % 3 - 1));
  }
}
