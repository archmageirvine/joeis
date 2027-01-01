package irvine.oeis.a319;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;

/**
 * A319773 Number of non-isomorphic intersecting set systems of weight n whose dual is also an intersecting set system.
 * @author Gregory Morse
 */
public class A319773 extends PrependSequence {

  /** Construct the sequence. */
  public A319773() {
    super(0, new ConnectedIncidenceSequence(Relation.DISTINCT_INTERSECTING, Relation.DISTINCT_INTERSECTING).skip(1), 1);
  }
}
