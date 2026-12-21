package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.BijectiveNumeration;
import irvine.oeis.LambdaSequence;

/**
 * A214678 a(n) = n represented in bijective base-8 numeration.
 * @author Gregory Morse
 */
public class A214678 extends LambdaSequence {

  /** Construct the sequence. */
  public A214678() {
    super(1, n -> BijectiveNumeration.encode(Z.valueOf(n), 8));
  }
}
