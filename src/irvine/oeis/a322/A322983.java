package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322983 Number of iterations of A011371(x) = x - A000120(x) needed to reach an odd number, when starting from x = n.
 * @author Gregory Morse
 */
public class A322983 extends LambdaSequence {

  protected A322983(final int multiplier) {
    super(1, n -> {
      long k = multiplier * n;
      int steps = 0;
      while ((k & 1) == 0) {
        k -= Long.bitCount(k);
        ++steps;
      }
      return Z.valueOf(steps);
    });
  }

  /** Construct the sequence. */
  public A322983() {
    this(1);
  }
}
