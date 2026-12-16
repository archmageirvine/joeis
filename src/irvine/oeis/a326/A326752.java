package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326752 BII-numbers of hypertrees.
 * @author Gregory Morse
 */
public class A326752 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326752() {
    super(Relation.ANTICHAIN, s -> s.connected() && s.forest());
  }
}
