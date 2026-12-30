package irvine.oeis.a340;

import irvine.oeis.DirectSequence;

/**
 * A340402 For any number n &gt;= 0 with binary expansion Sum_{k = 0..w} b(k)*2^k, a(n) = (b(0)*A340400(0)) XOR ... XOR (b(w)*A340400(w)) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A340402 extends A340401 {

  /** Construct the sequence. */
  public A340402() {
    super(DirectSequence.create(new A340400()));
  }
}
