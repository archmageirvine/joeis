package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327106
 * @author Gregory Morse
 */
public class A327106 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327106() {
    super(Relation.ANY, s -> s.maxDegree() == 2);
  }
}
