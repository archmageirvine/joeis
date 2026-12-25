package irvine.oeis.a372;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.JacobsthalRepresentations;
import irvine.oeis.base.JacobsthalRepresentations.Minimum;

/**
 * A372557 Numbers k such that the least number of Jacobsthal numbers that add up to k, A372555(k), is less than the number needed with the greedy algorithm, A265745(k).
 * @author Gregory Morse
 */
public class A372557 extends FilterSequence {

  /** Construct the sequence. */
  public A372557() {
    this(new Minimum());
  }

  private A372557(final Minimum minimum) {
    super(1, new A000027(), k -> JacobsthalRepresentations.greedy(k, 1).intValueExact() > minimum.count(k.intValueExact()));
  }
}
