package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A270706 Number of ordered ways to write n as x^2*T(x) + y^2 + T(z), where x, y and z are integers with x nonzero, y positive and z nonnegative, and T(m) denotes the triangular number m*(m+1)/2.
 * @author Gregory Morse
 */
public class A270706 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270706() {
    super(1, k -> k.divide2().add(1).pow(3).multiply(k.divide2().add(k.isEven() ? 0 : 2)).divide2(), k -> k.add(1).square(), Functions.TRIANGULAR::z);
  }
}
