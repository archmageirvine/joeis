package irvine.oeis.a330;

import irvine.oeis.base.TernaryRunLengths;

/**
 * A330166 Length of the longest run of 0's in the ternary expression of n.
 * @author Gregory Morse
 */
public class A330166 extends TernaryRunLengths {

  @Override
  protected int select(final int[] lengths) {
    return lengths[0];
  }
}
