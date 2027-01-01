package irvine.oeis.a345;

import irvine.oeis.Combiner;
import irvine.oeis.a003.A003958;

/**
 * A345047 a(n) = A003958(n) / A345046(n), where A003958(n) is multiplicative with a(p^e) = (p-1)^e, and A345046(n) gives the least common multiple of the same factors.
 * @author Gregory Morse
 */
public class A345047 extends Combiner {

  /** Construct the sequence. */
  public A345047() {
    super(1, new A003958(), new A345046(), DIVIDE);
  }
}
