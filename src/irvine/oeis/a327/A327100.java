package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327100 BII-numbers of antichains of sets with cut-connectivity 1.
 * @author Gregory Morse
 */
public class A327100 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327100() {
    super(Relation.ANTICHAIN, s -> s.cutConnectivity() == 1);
  }
}
