package irvine.oeis.a276;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a256.A256450;

/**
 * A276947 First differences of A256450: a(n) = A256450(n) - A256450(n-1).
 * @author Gregory Morse
 */
public class A276947 extends DifferenceSequence {

  /** Construct the sequence. */
  public A276947() {
    super(1, new A256450());
  }
}
