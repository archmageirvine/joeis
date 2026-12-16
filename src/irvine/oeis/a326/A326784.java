package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326784 BII-numbers of regular set-systems.
 * @author Gregory Morse
 */
public class A326784 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326784() {
    super(Relation.ANY, s -> s.regular());
  }
}
