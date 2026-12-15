package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326966
 * @author Gregory Morse
 */
public class A326966 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326966() {
    super(Relation.ANY, s -> s.weakDualAntichain());
  }
}
