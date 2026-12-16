package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327098 BII-numbers of set-systems with cut-connectivity 1.
 * @author Gregory Morse
 */
public class A327098 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327098() {
    super(Relation.ANY, s -> s.cutConnectivity() == 1);
  }
}
