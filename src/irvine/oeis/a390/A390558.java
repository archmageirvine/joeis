package irvine.oeis.a390;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a051.A051377;

/**
 * A390558 Numbers whose square is an exponential abundant number.
 * @author Gregory Morse
 */
public class A390558 extends FilterSequence {

  private static final A051377 SIGMA = new A051377();

  /** Construct the sequence. */
  public A390558() {
    super(1, new A000027(), n -> SIGMA.a(n.square()).compareTo(n.square().multiply2()) > 0);
  }
}
