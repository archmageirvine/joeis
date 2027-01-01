package irvine.oeis.a182;

import irvine.oeis.FilterSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a138.A138135;

/**
 * A182734 Number of parts in all partitions of 2n that do not contain 1 as a part.
 * @author Gregory Morse
 */
public class A182734 extends FilterSequence {

  /** Construct the sequence. */
  public A182734() {
    super(0, new PrependSequence(0, new A138135(), 0), (k, n) -> (k & 1) == 0);
  }
}
