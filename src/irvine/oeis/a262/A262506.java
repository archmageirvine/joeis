package irvine.oeis.a262;

import irvine.oeis.Combiner;
import irvine.oeis.a259.A259934;

/**
 * A262506 a(n) = A262503(n) - A259934(n).
 * @author Gregory Morse
 */
public class A262506 extends Combiner {

  /** Construct the sequence. */
  public A262506() {
    super(0, new A262503(), new A259934(), SUBTRACT);
  }
}
