package irvine.oeis.a368;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A368421 Number of non-isomorphic set multipartitions of weight n contradicting a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368421 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A368421() {
    // Any good components, together with a nonempty multiset of bad components.
    super(0, new A368422(), new EulerTransform(0, new ConnectedIncidenceSequence(ConnectedIncidenceSequence.Type.REPEATED, false).skip(1), 0));
  }
}
