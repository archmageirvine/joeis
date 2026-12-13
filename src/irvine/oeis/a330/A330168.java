package irvine.oeis.a330;

import irvine.oeis.base.TernaryRunLengths;

/**
 * A330168
 * @author Gregory Morse
 */
public class A330168 extends TernaryRunLengths {

  @Override
  protected int select(final int[] lengths) {
    return lengths[2];
  }
}
