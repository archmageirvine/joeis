package irvine.oeis.a256;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a257.A257509;

/**
 * A256489 First differences of A257509: a(n) = A257509(n+1) - A257509(n).
 * @author Gregory Morse
 */
public class A256489 extends DifferenceSequence {

  /** Construct the sequence. */
  public A256489() {
    super(1, new A257509());
  }
}
