package irvine.oeis.a368;

import irvine.oeis.transform.EulerTransform;

/**
 * A368098 Number of non-isomorphic multiset partitions of weight n satisfying a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368098 extends EulerTransform {

  /** Construct the sequence. */
  public A368098() {
    super(0, new A368412().skip(1), 1);
  }
}
