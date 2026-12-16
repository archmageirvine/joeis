package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326966 BII-numbers of set-systems whose dual is a weak antichain.
 * @author Gregory Morse
 */
public class A326966 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326966() {
    super(Relation.ANY, s -> s.weakDualAntichain());
  }
}
