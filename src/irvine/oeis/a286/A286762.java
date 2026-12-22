package irvine.oeis.a286;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a195.A195441;

/**
 * A286762 Indices k such that A195441(k) = A195441(k+1).
 * @author Gregory Morse
 */
public class A286762 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A286762() {
    super(1, 0, new DifferenceSequence(0, new A195441()), 0);
  }
}
