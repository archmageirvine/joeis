package irvine.oeis.a395;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A395542 Numbers whose number of nonzero digits is identical in base 2 and 5.
 * @author Gregory Morse
 */
public class A395542 extends FilterSequence {

  /** Construct the sequence. */
  public A395542() {
    super(1, new A001477(), n -> n.toString(5).chars().filter(c -> c != '0').count() == n.bitCount());
  }
}
