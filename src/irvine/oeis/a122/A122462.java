package irvine.oeis.a122;

import irvine.oeis.Combiner;

/**
 * A122462 a(n) = gcd(b(n-1),b(n)), where b(i) = A122280(i).
 * @author Gregory Morse
 */
public class A122462 extends Combiner {

  /** Construct the sequence. */
  public A122462() {
    super(3, new A122280().skip(1), new A122280().skip(2), GCD);
  }
}
