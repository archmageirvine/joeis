package irvine.oeis.a111;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a002.A002144;
import irvine.oeis.a002.A002145;

/**
 * A111745 a(2k-1) = k-th prime congruent to 3 mod 4, a(2k) = k-th prime congruent to 1 mod 4.
 * @author Gregory Morse
 */
public class A111745 extends InterleaveSequence {

  /** Construct the sequence. */
  public A111745() {
    super(1, new A002145(), new A002144());
  }
}
