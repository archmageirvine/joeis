package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326785 BII-numbers of uniform regular set-systems.
 * @author Gregory Morse
 */
public class A326785 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326785() {
    super(Relation.ANY, s -> s.uniform() && s.regular());
  }
}
