package irvine.oeis.a333;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A333620 Numbers that are divisible by the total number of 1's in the dual Zeckendorf representations of all their divisors (A333618).
 * @author Gregory Morse
 */
public class A333620 extends FilterSequence {

  private static final A333618 DUAL = new A333618();

  /** Construct the sequence. */
  public A333620() {
    super(1, new A000027(), n -> n.mod(DUAL.a(n)).isZero());
  }
}
