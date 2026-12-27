package irvine.oeis.a137;

import irvine.oeis.FilterSequence;
import irvine.oeis.a024.A024675;

/**
 * A137263 Interprimes (A024675) == 2 (mod 3).
 * @author Gregory Morse
 */
public class A137263 extends FilterSequence {

  /** Construct the sequence. */
  public A137263() {
    super(1, new A024675(), k -> k.mod(3) == 2);
  }
}
