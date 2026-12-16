package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327108 BII-numbers of set-systems with spanning edge-connectivity 2.
 * @author Gregory Morse
 */
public class A327108 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327108() {
    super(Relation.ANY, s -> s.spanningConnectivity() == 2);
  }
}
