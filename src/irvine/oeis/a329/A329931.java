package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329931 Reversal of base-n digits of largest prime &lt; n^3.
 * @author Gregory Morse
 */
public class A329931 extends LambdaSequence {

  /** Construct the sequence. */
  public A329931() {
    super(2, n -> Functions.REVERSE.z(n, Functions.PREV_PRIME.z(Z.valueOf(n).pow(3))));
  }
}
