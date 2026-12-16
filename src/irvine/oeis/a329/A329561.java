package irvine.oeis.a329;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A329561 BII-numbers of intersecting antichains of sets.
 * @author Gregory Morse
 */
public class A329561 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A329561() {
    super(Relation.ANTICHAIN, s -> s.intersecting());
  }
}
