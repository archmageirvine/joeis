package irvine.oeis.a258;

import irvine.oeis.UnitFactorsRows;
import irvine.oeis.a000.A000027;

/**
 * A258446 Irregular triangular array read by rows.  Row n gives the decomposition of the multiplicative group of integers modulo n as a direct product of cyclic groups C_1 X C_2 X ... X C_k, where |C_i| divides |C_j|, i&gt;j.
 * @author Gregory Morse
 */
public class A258446 extends UnitFactorsRows {

  /** Construct the sequence. */
  public A258446() {
    super(1, new A000027(), false);
  }
}
