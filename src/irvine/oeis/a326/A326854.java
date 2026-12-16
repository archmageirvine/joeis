package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326854 BII-numbers of T_0 (costrict), pairwise intersecting set-systems where every two vertices appear together in some edge (cointersecting).
 * @author Gregory Morse
 */
public class A326854 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326854() {
    super(Relation.ANY, s -> s.separating() && s.intersecting() && s.cointersecting());
  }
}
