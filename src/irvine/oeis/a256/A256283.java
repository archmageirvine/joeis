package irvine.oeis.a256;

import irvine.oeis.InverseSequence;
import irvine.oeis.a257.A257905;

/**
 * A256283 Smallest m such that A257905(m) = n.
 * @author Gregory Morse
 */
public class A256283 extends InverseSequence {

  /** Construct the sequence. */
  public A256283() {
    super(0, 0, new A257905(), 1);
  }
}
