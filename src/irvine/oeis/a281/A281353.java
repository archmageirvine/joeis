package irvine.oeis.a281;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a280.A280985;

/**
 * A281353 Fixed points in A280985.
 * @author Gregory Morse
 */
public class A281353 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A281353() {
    super(1, 1, new A280985(), FilterSequence.FIXED_POINT);
  }
}
