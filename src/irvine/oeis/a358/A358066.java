package irvine.oeis.a358;

import irvine.oeis.a357.A357443;

/**
 * A358066 Inventory sequence: record where the 1's, 2's, etc. are located starting with a(1) = 1, a(2) = 1 (see example).
 * @author Gregory Morse
 */
public class A358066 extends A357443 {

  @Override
  protected int limit(final int stage) {
    return stage;
  }
}
