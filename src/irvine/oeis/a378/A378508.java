package irvine.oeis.a378;

import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A378508 Values taken by phi(phi(m)) (A010554).
 * @author Gregory Morse
 */
public class A378508 extends FilterSequence {

  /** Construct the sequence. */
  public A378508() {
    super(1, new A000027(), TotientPreimages::isDoubleTotient);
  }
}
