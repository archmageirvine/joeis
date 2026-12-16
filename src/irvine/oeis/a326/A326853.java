package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326853 BII-numbers of set-systems where every two covered vertices appear together in some edge (cointersecting).
 * @author Gregory Morse
 */
public class A326853 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326853() {
    super(Relation.ANY, s -> s.cointersecting());
  }
}
