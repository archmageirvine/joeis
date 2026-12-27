package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.a120.A120841;

/**
 * A122212 a(n) is the n-th integer among the positive integers coprime to the sum of the divisors of n.
 * @author Gregory Morse
 */
public class A122212 extends A120841 {

  /** Construct the sequence. */
  public A122212() {
    super(Functions.SIGMA1);
  }
}
