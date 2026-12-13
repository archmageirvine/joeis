package irvine.oeis.a002;

import irvine.math.group.ReducedTotientRange;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A002174 Values taken by reduced totient function psi(n).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002174 extends FilterSequence {

  /** Construct the sequence. */
  public A002174() {
    super(new A000027(), ReducedTotientRange::contains);
  }
}
