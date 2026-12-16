package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326879 BII-numbers of connected connectedness systems.
 * @author Gregory Morse
 */
public class A326879 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326879() {
    super(Relation.ANY, s -> s.connected() && s.unionClosed(true));
  }
}
