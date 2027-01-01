package irvine.oeis.a255;

import irvine.oeis.Combiner;

/**
 * A255481 a(n) = gcd(b(n),b(n-1)), where b(n) = A255582(n).
 * @author Gregory Morse
 */
public class A255481 extends Combiner {

  /** Construct the sequence. */
  public A255481() {
    super(2, new A255582(), new A255582().skip(1), GCD);
  }
}
