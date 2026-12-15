package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326750
 * @author Gregory Morse
 */
public class A326750 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326750() {
    super(Relation.ANTICHAIN, s -> s.connected());
  }
}
