package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326913
 * @author Gregory Morse
 */
public class A326913 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326913() {
    super(Relation.ANY, s -> s.unionClosed(false) && s.intersectionClosed() && s.intersecting());
  }
}
