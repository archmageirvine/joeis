package irvine.oeis.a330;

import irvine.oeis.base.TernaryRunLengths;

/**
 * A330168 Length of the longest run of 2's in the ternary expression of n.
 * @author Gregory Morse
 */
public class A330168 extends TernaryRunLengths {

  @Override
  protected int select(final int[] lengths) {
    return lengths[2];
  }
}
