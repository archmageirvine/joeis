package irvine.oeis.a118;

import irvine.oeis.a101.A101267;

/**
 * A118317 a(2n-1)= smallest positive integer not occurring among the earlier terms of the sequence. a(2n) = the a(n)th positive integer among those positive integers not occurring earlier in the sequence.
 * @author Gregory Morse
 */
public class A118317 extends A101267 {

  @Override
  protected int rank(final int n) {
    return (n & 1) == 1 ? 1 : term(n / 2);
  }
}
