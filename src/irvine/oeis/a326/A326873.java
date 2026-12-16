package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326873 BII-numbers of connectedness systems without singletons.
 * @author Gregory Morse
 */
public class A326873 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326873() {
    super(Relation.ANY, s -> s.unionClosed(true) && !s.hasSingleton());
  }
}
