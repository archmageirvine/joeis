package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326947 BII-numbers of T_0 set-systems.
 * @author Gregory Morse
 */
public class A326947 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326947() {
    super(Relation.ANY, s -> s.separating());
  }
}
