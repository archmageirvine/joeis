package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326905 BII-numbers of set-systems (without {}) closed under intersection.
 * @author Gregory Morse
 */
public class A326905 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326905() {
    super(Relation.ANY, s -> s.intersectionClosed() && s.intersecting());
  }
}
