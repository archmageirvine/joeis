package irvine.oeis.a124;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072569;

/**
 * A124619 Odd interprimes divisible by 13.
 * @author Gregory Morse
 */
public class A124619 extends FilterSequence {

  /** Construct the sequence. */
  public A124619() {
    super(1, new A072569(), k -> k.mod(13) == 0);
  }
}
