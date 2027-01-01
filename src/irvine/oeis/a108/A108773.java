package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A108773 Concatenation of n and the sum of the digits of n.
 * @author Gregory Morse
 */
public class A108773 extends LambdaSequence {

  /** Construct the sequence. */
  public A108773() {
    super(0, n -> new Z(Long.toString(n) + Functions.DIGIT_SUM.l(n)));
  }
}
