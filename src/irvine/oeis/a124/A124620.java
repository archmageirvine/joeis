package irvine.oeis.a124;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072569;

/**
 * A124620 Odd interprimes divisible by 17.
 * @author Gregory Morse
 */
public class A124620 extends FilterSequence {

  /** Construct the sequence. */
  public A124620() {
    super(1, new A072569(), k -> k.mod(17) == 0);
  }
}
