package irvine.oeis.a108;

import irvine.oeis.a008.A008586;
import irvine.oeis.a357.A357860;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A108502 Number of factorizations of 4*n into distinct even numbers.
 * @author Gregory Morse
 */
public class A108502 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A108502() {
    super(1, new A357860(), new A008586());
  }
}
