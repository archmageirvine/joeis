package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348007 Starting value of the longest run of halving steps in the trajectory from n to 1 in the Collatz map (or 3x+1 problem), or -1 if no such trajectory exists.
 * @author Gregory Morse
 */
public class A348007 extends LambdaSequence {

  /** Construct the sequence. */
  public A348007() {
    super(2, n -> {
      Z x = Z.valueOf(n);
      Z best = x;
      while (!x.isOne()) {
        if (x.getLowestSetBit() > best.getLowestSetBit() || (x.getLowestSetBit() == best.getLowestSetBit() && x.compareTo(best) > 0)) {
          best = x;
        }
        x = Functions.COLLATZ.z(x);
      }
      return best;
    });
  }
}
