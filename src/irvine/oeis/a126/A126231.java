package irvine.oeis.a126;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072569;

/**
 * A126231 Odd interprimes divisible by 19.
 * @author Gregory Morse
 */
public class A126231 extends FilterSequence {

  /** Construct the sequence. */
  public A126231() {
    super(1, new A072569(), k -> k.mod(19) == 0);
  }
}
