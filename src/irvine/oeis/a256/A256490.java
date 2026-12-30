package irvine.oeis.a256;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a257.A257512;

/**
 * A256490 First differences of A257512: a(n) = A257512(n+1) - A257512(n).
 * @author Gregory Morse
 */
public class A256490 extends DifferenceSequence {

  /** Construct the sequence. */
  public A256490() {
    super(1, new A257512());
  }
}
