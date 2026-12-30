package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A214210 Trebled Thue-Morse sequence: the A010060 sequence replacing 0 with 0,0,0 and 1 with 1,1,1.
 * @author Gregory Morse
 */
public class A214210 extends LambdaSequence {

  /** Construct the sequence. */
  public A214210() {
    super(0, n -> Functions.THUE_MORSE.z(n / 3));
  }
}
