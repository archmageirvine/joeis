package irvine.oeis.a213;

import irvine.oeis.a005.A005187;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A213717 Terms of A005187 not found in A179016.
 * @author Gregory Morse
 */
public class A213717 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A213717() {
    super(1, new A005187(), new A213716());
  }
}
