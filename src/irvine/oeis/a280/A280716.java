package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.oeis.SparseRationalProductSequence;

/**
 * A280716 Expansion of Product_{k&gt;=2} (1 + mu(2*k-1)^2*x^(2*k-1)), where mu() is the Moebius function (A008683).
 * @author Gregory Morse
 */
public class A280716 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A280716() {
    super(0, new Term[] {new Term(k -> 2L * k + 1, k -> Math.abs(Functions.MOBIUS.l(2L * k + 1)))}, new Term[0]);
  }
}
