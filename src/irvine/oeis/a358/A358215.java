package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a048.A048103;

/**
 * A358215 Numbers k for which there is no prime p such that p^p divides the arithmetic derivative of k, A003415(k).
 * @author Gregory Morse
 */
public class A358215 extends FilterSequence {

  private static final A048103 FREE = new A048103();

  /** Construct the sequence. */
  public A358215() {
    super(1, new A000027(), n -> !n.isOne() && FREE.is(Functions.ARD.z(n)));
  }
}
