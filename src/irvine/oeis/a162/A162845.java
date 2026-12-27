package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;

/**
 * A162845 Sum of digits of binomial(3n,n).
 * @author Gregory Morse
 */
public class A162845 extends LambdaSequence {

  /** Construct the sequence. */
  public A162845() {
    super(0, n -> Functions.DIGIT_SUM.z(Binomial.binomial(3 * n, n)));
  }
}
