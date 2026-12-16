package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327082 BII-numbers of set-systems with cut-connectivity 2.
 * @author Gregory Morse
 */
public class A327082 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327082() {
    super(Relation.ANY, s -> s.cutConnectivity() == 2);
  }
}
