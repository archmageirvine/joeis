package irvine.oeis.a126;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072569;

/**
 * A126229 Odd interprimes divisible by 7.
 * @author Gregory Morse
 */
public class A126229 extends FilterSequence {

  /** Construct the sequence. */
  public A126229() {
    super(1, new A072569(), k -> k.mod(7) == 0);
  }
}
