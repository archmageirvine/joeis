package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326875
 * @author Gregory Morse
 */
public class A326875 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326875() {
    super(Relation.ANY, s -> s.unionClosed(false));
  }
}
