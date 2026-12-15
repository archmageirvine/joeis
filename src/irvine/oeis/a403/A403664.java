package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403664 Average theta series of odd unimodular lattices in dimension 12.
 * @author Gregory Morse
 */
public class A403664 extends LambdaSequence {

  /** Construct the sequence. */
  public A403664() {
    super(0, n -> n == 0 ? Z.ONE : Jaguar.factor(n).sigma(5).subtract(n % 4 == 0 ? Jaguar.factor(n / 4).sigma(5).shiftLeft(6) : Z.ZERO).multiply(8));
  }
}
