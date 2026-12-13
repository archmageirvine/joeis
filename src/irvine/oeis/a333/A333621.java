package irvine.oeis.a333;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a300.A300837;

/**
 * A333621
 * @author Gregory Morse
 */
public class A333621 extends FilterSequence {

  private static final A300837 ORDINARY = new A300837();

  private static final A333618 DUAL = new A333618();

  /** Construct the sequence. */
  public A333621() {
    super(1, new A000027(), n -> n.mod(ORDINARY.a(n)).isZero() && n.mod(DUAL.a(n)).isZero());
  }
}
