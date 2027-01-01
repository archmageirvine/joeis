package irvine.oeis.a319;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;

/**
 * A319769 Number of non-isomorphic intersecting set multipartitions (multisets of sets) of weight n whose dual is also an intersecting set multipartition.
 * @author Gregory Morse
 */
public class A319769 extends PrependSequence {

  /** Construct the sequence. */
  public A319769() {
    super(0, new ConnectedIncidenceSequence(Relation.INTERSECTING, Relation.INTERSECTING).skip(1), 1);
  }
}
