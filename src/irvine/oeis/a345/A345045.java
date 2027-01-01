package irvine.oeis.a345;

import irvine.oeis.Combiner;
import irvine.oeis.a047.A047994;

/**
 * A345045 a(n) = A047994(n) / A345044(n), where A047994(n) is multiplicative with a(p^e) = p^e - 1, and A345044(n) gives the least common multiple of the same factors.
 * @author Gregory Morse
 */
public class A345045 extends Combiner {

  /** Construct the sequence. */
  public A345045() {
    super(1, new A047994(), new A345044(), DIVIDE);
  }
}
