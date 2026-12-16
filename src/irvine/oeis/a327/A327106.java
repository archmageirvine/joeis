package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327106 BII-numbers of set-systems with maximum degree 2.
 * @author Gregory Morse
 */
public class A327106 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327106() {
    super(Relation.ANY, s -> s.maxDegree() == 2);
  }
}
