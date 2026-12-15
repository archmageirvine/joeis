package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326701
 * @author Gregory Morse
 */
public class A326701 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326701() {
    super(Relation.DISJOINT, s -> true);
  }
}
