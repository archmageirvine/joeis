package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A280916 Number of dashes in International Morse numeral representation of n.
 * @author Gregory Morse
 */
public class A280916 extends LambdaSequence {

  /** Construct the sequence. */
  public A280916() {
    super(0, n -> Z.valueOf(5 * Functions.DIGIT_LENGTH.l(n) - A280913.dots(n)));
  }
}
