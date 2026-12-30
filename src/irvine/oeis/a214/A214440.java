package irvine.oeis.a214;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a046.A046825;

/**
 * A214440 Indices n for which A046825(n) is not larger than A046825(n-1).
 * @author Gregory Morse
 */
public class A214440 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A214440() {
    super(1, 1, new DifferenceSequence(new A046825()), k -> k.signum() <= 0);
  }
}
