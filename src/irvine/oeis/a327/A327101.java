package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327101 BII-numbers of 2-cut-connected set-systems (cut-connectivity &gt;= 2).
 * @author Gregory Morse
 */
public class A327101 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327101() {
    super(Relation.ANY, s -> s.cutConnectivity() >= 2);
  }
}
