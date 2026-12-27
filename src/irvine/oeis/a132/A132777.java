package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a004.A004431;

/**
 * A132777 Nonsquare numbers which are the sum of 2 distinct squares.
 * @author Gregory Morse
 */
public class A132777 extends FilterSequence {

  /** Construct the sequence. */
  public A132777() {
    super(1, new A004431(), k -> !k.isSquare());
  }
}
