package irvine.oeis.a343;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A343225 Primitive terms of A343218. Numbers k such that A343220(k) = 1.
 * @author Gregory Morse
 */
public class A343225 extends FilterSequence {

  private static final A343220 COUNTS = new A343220();

  /** Construct the sequence. */
  public A343225() {
    super(1, new A000027(), n -> COUNTS.a(n).isOne());
  }
}
