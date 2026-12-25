package irvine.oeis.a210;

import irvine.oeis.a194.A194446;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A210966 Sum of all region numbers of all parts of the n-th region of the modular table of partitions.
 * @author Gregory Morse
 */
public class A210966 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210966() {
    super(1, new A194446(), (n, v) -> v.multiply(n));
  }
}
