package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327097 BII-numbers of set-systems with non-spanning edge-connectivity 2.
 * @author Gregory Morse
 */
public class A327097 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327097() {
    super(Relation.ANY, s -> s.edgeConnectivity() == 2);
  }
}
