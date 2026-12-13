package irvine.oeis.a333;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a300.A300837;

/**
 * A333619 Numbers that are divisible by the total number of 1's in the Zeckendorf representations of all their divisors (A300837).
 * @author Gregory Morse
 */
public class A333619 extends FilterSequence {

  private static final A300837 ORDINARY = new A300837();

  /** Construct the sequence. */
  public A333619() {
    super(1, new A000027(), n -> n.mod(ORDINARY.a(n)).isZero());
  }
}
