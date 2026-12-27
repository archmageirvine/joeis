package irvine.oeis.a126;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072569;

/**
 * A126228 Odd interprimes divisible by 5.
 * @author Gregory Morse
 */
public class A126228 extends FilterSequence {

  /** Construct the sequence. */
  public A126228() {
    super(1, new A072569(), k -> k.mod(5) == 0);
  }
}
