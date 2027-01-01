package irvine.oeis.a103;

import irvine.oeis.a102.A102712;

/**
 * A103421 Number of compositions of n in which the greatest part is odd.
 * @author Gregory Morse
 */
public class A103421 extends A102712 {

  @Override
  protected long weight(final int k) {
    return k & 1;
  }
}
