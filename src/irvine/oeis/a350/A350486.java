package irvine.oeis.a350;

import irvine.oeis.FilterSequence;
import irvine.oeis.a319.A319238;
import irvine.oeis.a339.A339846;
import irvine.oeis.a339.A339890;

/**
 * A350486 Numbers that have an equal number of even- and odd-length unordered factorizations and also an equal number of even- and odd-length unordered factorizations into distinct factors.
 * @author Gregory Morse
 */
public class A350486 extends FilterSequence {

  /** Construct the sequence. */
  public A350486() {
    super(1, new A319238(), n -> new A339846().a(n).equals(new A339890().a(n)));
  }
}
