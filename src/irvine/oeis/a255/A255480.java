package irvine.oeis.a255;

import irvine.oeis.Combiner;

/**
 * A255480 a(n) = gcd(b(n),b(n-2)), where b(n) = A255582(n).
 * @author Gregory Morse
 */
public class A255480 extends Combiner {

  /** Construct the sequence. */
  public A255480() {
    super(3, new A255582(), new A255582().skip(2), GCD);
  }
}
