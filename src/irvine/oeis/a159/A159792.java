package irvine.oeis.a159;

import irvine.oeis.a139.A139250;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A159792 Bisection of toothpick sequence A139250.
 * @author Gregory Morse
 */
public class A159792 extends AffineSubsequence {

  /** Construct the sequence. */
  public A159792() {
    super(1, new A139250(), 2, -1);
  }
}
