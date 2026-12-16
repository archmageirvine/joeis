package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327102 BII-numbers of set-systems with non-spanning edge-connectivity &gt;= 2.
 * @author Gregory Morse
 */
public class A327102 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327102() {
    super(Relation.ANY, s -> s.edgeConnectivity() >= 2);
  }
}
