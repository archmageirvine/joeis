package irvine.oeis.a330;

import irvine.oeis.base.TernaryRunLengths;

/**
 * A330167 Length of the longest run of 1's in the ternary expression of n.
 * @author Gregory Morse
 */
public class A330167 extends TernaryRunLengths {

  @Override
  protected int select(final int[] lengths) {
    return lengths[1];
  }
}
