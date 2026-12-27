package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321617 Last term of the first occurrence of n consecutive odd squarefree composite numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321617 extends FiniteSequence {

  protected A321617(final boolean start) {
    super(1, FINITE, new int[0]);
    // Nine consecutive odd numbers always include a multiple of 9.
    int run = 0;
    for (long k = 3; size() < 8; k += 2) {
      run = Functions.MOBIUS.i(k) != 0 && Functions.OMEGA.i(k) > 1 ? run + 1 : 0;
      if (run > size()) {
        add(Z.valueOf(start ? k - 2L * (run - 1) : k));
      }
    }
  }

  /** Construct the sequence. */
  public A321617() {
    this(false);
  }
}
