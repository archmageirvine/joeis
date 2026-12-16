package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327061 BII-numbers of pairwise intersecting set-systems where every two covered vertices appear together in some edge (cointersecting).
 * @author Gregory Morse
 */
public class A327061 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327061() {
    super(Relation.ANY, s -> s.intersecting() && s.cointersecting());
  }
}
