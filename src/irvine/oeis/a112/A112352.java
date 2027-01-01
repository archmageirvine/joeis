package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A112352 Triangular numbers that are the sum of two distinct positive triangular numbers.
 * @author Gregory Morse
 */
public class A112352 extends FilterSequence {

  /** Construct the sequence. */
  public A112352() {
    super(1, new A000217(), n -> {
      // 4*T(k)+1 = k^2 + (k+1)^2. Exclude the trivial representation
      // and the equal summands from the count of triangular pairs.
      return Functions.SIGMA0.l(n.multiply(4).add(1)) >= 4;
    });
  }
}
