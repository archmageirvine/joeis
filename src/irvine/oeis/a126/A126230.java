package irvine.oeis.a126;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072569;

/**
 * A126230 Odd interprimes divisible by 11.
 * @author Gregory Morse
 */
public class A126230 extends FilterSequence {

  /** Construct the sequence. */
  public A126230() {
    super(1, new A072569(), k -> k.mod(11) == 0);
  }
}
