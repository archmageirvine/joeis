package irvine.oeis.a152;

import irvine.oeis.FilterSequence;
import irvine.oeis.a151.A151999;

/**
 * A152000 a(n) is squarefree and such that for every prime p|a(n) and every prime q|p-1 then q|a(n) holds.
 * @author Gregory Morse
 */
public class A152000 extends FilterSequence {

  /** Construct the sequence. */
  public A152000() {
    super(1, new A151999().skip(), SQUAREFREE);
  }
}
