package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A232566 Let x(0)x(1)x(2)... x(q) denote the decimal expansion of n and sopf(n) the sum of the distinct prime divisors of n. Sequence lists the numbers n  such that x(0)/sopf(n) + x(1)/sopf(n) + ... + x(q)/sopf(n) + x(0)*x(1)*x(2)*...*x(q)/sopf(n) is an integer.
 * @author Gregory Morse
 */
public class A232566 extends FilterSequence {

  /** Construct the sequence. */
  public A232566() {
    super(1, new A000027(), n -> !n.isOne() && Functions.DIGIT_SUM.z(n).add(Functions.DIGIT_PRODUCT.z(n)).mod(Functions.SOPF.z(n)).isZero());
  }
}
