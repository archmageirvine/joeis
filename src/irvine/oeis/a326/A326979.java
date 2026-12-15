package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326979
 * @author Gregory Morse
 */
public class A326979 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326979() {
    super(Relation.ANY, s -> s.separating() && s.weakDualAntichain());
  }
}
