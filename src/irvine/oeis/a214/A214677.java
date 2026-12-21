package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.BijectiveNumeration;
import irvine.oeis.LambdaSequence;

/**
 * A214677 a(n) = n represented in bijective base-7 numeration.
 * @author Gregory Morse
 */
public class A214677 extends LambdaSequence {

  /** Construct the sequence. */
  public A214677() {
    super(1, n -> BijectiveNumeration.encode(Z.valueOf(n), 7));
  }
}
