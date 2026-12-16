package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326910 BII-numbers of pairwise intersecting set-systems.
 * @author Gregory Morse
 */
public class A326910 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326910() {
    super(Relation.ANY, s -> s.intersecting());
  }
}
