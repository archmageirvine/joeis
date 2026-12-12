package irvine.oeis.a379;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057889;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A379471 Composition of bijective bit-reverse and Blue code, in this order: a(n) = A193231(A057889(n)).
 * @author Gregory Morse
 */
public class A379471 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A379471() {
    super(0, DirectSequence.create(new A193231()), new A057889());
  }
}
