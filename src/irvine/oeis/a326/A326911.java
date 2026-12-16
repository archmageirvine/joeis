package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326911 BII-numbers of set-systems with empty intersection.
 * @author Gregory Morse
 */
public class A326911 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326911() {
    super(Relation.ANY, s -> s.emptyIntersection());
  }
}
