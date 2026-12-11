package irvine.oeis.a108;

import irvine.oeis.a008.A008586;
import irvine.oeis.a349.A349906;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A108501 Number of factorizations of 4*n into even numbers.
 * @author Gregory Morse
 */
public class A108501 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A108501() {
    super(1, new A349906(), new A008586());
  }
}
