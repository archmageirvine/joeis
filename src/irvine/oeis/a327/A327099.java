package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327099 BII-numbers of set-systems with non-spanning edge-connectivity 1.
 * @author Gregory Morse
 */
public class A327099 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327099() {
    super(Relation.ANY, s -> s.edgeConnectivity() == 1);
  }
}
