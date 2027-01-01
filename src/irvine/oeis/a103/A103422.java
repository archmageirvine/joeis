package irvine.oeis.a103;

import irvine.oeis.a102.A102712;

/**
 * A103422 Number of compositions of n in which the greatest part is even.
 * @author Gregory Morse
 */
public class A103422 extends A102712 {

  @Override
  protected long weight(final int k) {
    return 1 - (k & 1);
  }
}
