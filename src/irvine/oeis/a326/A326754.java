package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326754
 * @author Gregory Morse
 */
public class A326754 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326754() {
    super(Relation.ANY, s -> s.initial());
  }
}
