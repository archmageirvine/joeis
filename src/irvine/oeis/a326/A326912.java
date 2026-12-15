package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326912
 * @author Gregory Morse
 */
public class A326912 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326912() {
    super(Relation.ANY, s -> s.intersecting() && s.emptyIntersection());
  }
}
