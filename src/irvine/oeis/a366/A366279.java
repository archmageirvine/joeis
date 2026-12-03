package irvine.oeis.a366;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057889;
import irvine.oeis.a278.A278531;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A366279 The least number with same prime signature as A366275, where A366275(n) = A163511(A057889(n)).
 * @author Gregory Morse
 */
public class A366279 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A366279() {
    super(0, DirectSequence.create(new A278531()), new A057889());
  }
}
