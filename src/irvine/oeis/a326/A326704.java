package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326704
 * @author Gregory Morse
 */
public class A326704 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326704() {
    super(Relation.ANTICHAIN, s -> true);
  }
}
