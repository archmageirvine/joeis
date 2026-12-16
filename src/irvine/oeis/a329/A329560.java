package irvine.oeis.a329;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A329560 BII-numbers of antichains of sets with empty intersection.
 * @author Gregory Morse
 */
public class A329560 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A329560() {
    super(Relation.ANTICHAIN, s -> s.emptyIntersection());
  }
}
