package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326788 BII-numbers of simple labeled graphs.
 * @author Gregory Morse
 */
public class A326788 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326788() {
    super(Relation.ANY, s -> s.graph());
  }
}
