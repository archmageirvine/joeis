package irvine.oeis.a368;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A368097 Number of non-isomorphic multiset partitions of weight n contradicting a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368097 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A368097() {
    // Any good components, together with a nonempty multiset of bad components.
    super(0, new A368098(), new EulerTransform(0, new A368411().skip(1), 0));
  }
}
