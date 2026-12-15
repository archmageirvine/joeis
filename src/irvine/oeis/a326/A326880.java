package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326880
 * @author Gregory Morse
 */
public class A326880 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326880() {
    super(Relation.ANY, s -> s.intersectionClosed());
  }
}
