package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A284318 Triangle read by rows in which row n lists divisors d of n such that n divides d^n.
 * @author Gregory Morse
 */
public class A284318 extends DivisorRows {

  /** Construct the sequence. */
  public A284318() {
    super(1, 1, n -> filter(divisors(n), d -> d.mod(Functions.RAD.z(n)).isZero()));
  }
}
