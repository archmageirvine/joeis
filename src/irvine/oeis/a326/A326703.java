package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326703 BII-numbers of chains of nonempty sets.
 * @author Gregory Morse
 */
public class A326703 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326703() {
    super(Relation.CHAIN, s -> true);
  }
}
