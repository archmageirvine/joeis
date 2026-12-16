package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326874 BII-numbers of abstract simplicial complexes.
 * @author Gregory Morse
 */
public class A326874 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326874() {
    super(Relation.ANY, s -> s.simplicial());
  }
}
