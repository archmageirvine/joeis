package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326749 BII-numbers of connected set-systems.
 * @author Gregory Morse
 */
public class A326749 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326749() {
    super(Relation.ANY, s -> s.connected());
  }
}
