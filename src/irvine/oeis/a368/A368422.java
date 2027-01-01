package irvine.oeis.a368;

import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A368422 Number of non-isomorphic set multipartitions of weight n satisfying a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368422 extends EulerTransform {

  /** Construct the sequence. */
  public A368422() {
    super(0, new ConnectedIncidenceSequence(ConnectedIncidenceSequence.Type.REPEATED, true).skip(1), 1);
  }
}
