package irvine.oeis.a330;

import irvine.oeis.base.TernaryRunLengths;

/**
 * A330167
 * @author Gregory Morse
 */
public class A330167 extends TernaryRunLengths {

  @Override
  protected int select(final int[] lengths) {
    return lengths[1];
  }
}
