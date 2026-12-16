package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327109 BII-numbers of set-systems with spanning edge-connectivity &gt;= 2.
 * @author Gregory Morse
 */
public class A327109 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327109() {
    super(Relation.ANY, s -> s.spanningConnectivity() >= 2);
  }
}
