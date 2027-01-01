package irvine.oeis.a157;

import irvine.oeis.a143.A143615;

/**
 * A157031 Triangle A054521 * A157019, where A054521 = an infinite lower triangular matrix and A157019 = a vector [1, 2, 2, 4, 2, 8, 2, 10, 8, ...].
 * @author Gregory Morse
 */
public class A157031 extends A143615 {

  /** Construct the sequence. */
  public A157031() {
    super(new A157019());
  }
}
