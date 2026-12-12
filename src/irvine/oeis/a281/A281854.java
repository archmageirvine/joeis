package irvine.oeis.a281;

import irvine.oeis.UnitFactorsRows;
import irvine.oeis.a033.A033949;

/**
 * A281854 Irregular triangle read by rows. Row n gives the orders of the cyclic groups appearing as factors in the direct product decomposition of the abelian non-cyclic multiplicative groups of integers modulo A033949(n).
 * @author Gregory Morse
 */
public class A281854 extends UnitFactorsRows {

  /** Construct the sequence. */
  public A281854() {
    super(1, new A033949(), true);
  }
}
