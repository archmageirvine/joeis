package irvine.oeis.a332;

import irvine.oeis.base.TernaryRunLengths;

/**
 * A332025 Sum of the lengths of the longest runs of 0, 1, and 2 in the ternary expression of n.
 * @author Gregory Morse
 */
public class A332025 extends TernaryRunLengths {

  @Override
  protected int select(final int[] lengths) {
    return lengths[0] + lengths[1] + lengths[2];
  }
}
