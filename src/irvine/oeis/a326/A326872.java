package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326872 BII-numbers of connectedness systems.
 * @author Gregory Morse
 */
public class A326872 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326872() {
    super(Relation.ANY, s -> s.unionClosed(true));
  }
}
