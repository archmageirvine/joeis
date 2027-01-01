package irvine.oeis.a127;

import irvine.oeis.Combiner;

/**
 * A127203 a(n) = gcd(A127202(n), A127202(n+1)).
 * @author Gregory Morse
 */
public class A127203 extends Combiner {

  /** Construct the sequence. */
  public A127203() {
    super(1, new A127202(), new A127202().skip(1), GCD);
  }
}
