package irvine.oeis.a368;

import irvine.oeis.transform.EulerTransform;

/**
 * A368095 Number of non-isomorphic set-systems of weight n satisfying a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368095 extends EulerTransform {

  /** Construct the sequence. */
  public A368095() {
    super(0, new A368410().skip(1), 1);
  }
}
