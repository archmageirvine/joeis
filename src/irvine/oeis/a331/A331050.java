package irvine.oeis.a331;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a001.A001055;

/**
 * A331050 Positive integers whose number of factorizations into factors &gt; 1 (A001055) is odd.
 * @author Gregory Morse
 */
public class A331050 extends FilterSequence {

  /** Construct the sequence. */
  public A331050() {
    super(1, new A000027(), n -> new A001055().a(n).isOdd());
  }
}
