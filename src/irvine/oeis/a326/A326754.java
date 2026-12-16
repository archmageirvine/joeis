package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326754 BII-numbers of set-systems covering an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A326754 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326754() {
    super(Relation.ANY, s -> s.initial());
  }
}
