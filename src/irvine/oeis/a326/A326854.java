package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326854
 * @author Gregory Morse
 */
public class A326854 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326854() {
    super(Relation.ANY, s -> s.separating() && s.intersecting() && s.cointersecting());
  }
}
