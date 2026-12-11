package irvine.oeis.a319;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a339.A339846;
import irvine.oeis.a339.A339890;

/**
 * A319240 Positions of zeros in A316441, the list of coefficients in the expansion of Product_{n &gt; 1} 1/(1 + 1/n^s).
 * @author Gregory Morse
 */
public class A319240 extends FilterSequence {

  /** Construct the sequence. */
  public A319240() {
    super(1, new A000027(), n -> new A339846().a(n).equals(new A339890().a(n)));
  }
}
