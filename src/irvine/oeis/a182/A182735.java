package irvine.oeis.a182;

import irvine.oeis.FilterSequence;
import irvine.oeis.a138.A138135;

/**
 * A182735 Number of parts in all partitions of 2n+1 that do not contain 1 as a part.
 * @author Gregory Morse
 */
public class A182735 extends FilterSequence {

  /** Construct the sequence. */
  public A182735() {
    super(0, new A138135(), (k, n) -> (k & 1) != 0);
  }
}
