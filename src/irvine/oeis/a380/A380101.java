package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A380101 Numbers k such that omega(k-th triangular number) = 2, where omega = A001221.
 * @author Gregory Morse
 */
public class A380101 extends FilterSequence {

  /** Construct the sequence. */
  public A380101() {
    super(1, new A000027(), n -> Functions.OMEGA.i(n.multiply(n.add(1)).divide2()) == 2);
  }
}
