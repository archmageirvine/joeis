package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327110 BII-numbers of set-systems with spanning edge-connectivity 3.
 * @author Gregory Morse
 */
public class A327110 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327110() {
    super(Relation.ANY, s -> s.spanningConnectivity() == 3);
  }
}
