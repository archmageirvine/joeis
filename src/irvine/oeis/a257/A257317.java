package irvine.oeis.a257;

import irvine.oeis.a256.A256707;

/**
 * A257317 Number of unordered ways to write n as the sum of two distinct elements of the set {floor(x/3): 3*x-1 and 3*x+1 are twin prime} one of which is even.
 * @author Gregory Morse
 */
public class A257317 extends A256707 {

  @Override
  protected boolean acceptPair(final int k, final int m) {
    return super.acceptPair(k, m) && (k & m & 1) == 0;
  }
}
