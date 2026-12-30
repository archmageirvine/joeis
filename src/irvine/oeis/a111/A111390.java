package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A111390 a(1)=1. a(n) = smallest positive integer not occurring earlier in the sequence such that |d(a(n))-d(a(n-1))| = 1, where d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A111390 extends MexSequence {

  /** Construct the sequence. */
  public A111390() {
    super(1, (s, n) -> {
      final int d = Functions.TAU.i(s.previous());
      // An odd divisor count forces a square.
      if ((d & 1) == 0) {
        for (Z k = s.mex().sqrt(); ; k = k.add(1)) {
          final Z square = k.square();
          if (!s.contains(square) && Math.abs(Functions.TAU.i(square) - d) == 1) {
            return square;
          }
        }
      }
      return s.mex(k -> Math.abs(Functions.TAU.i(k) - d) == 1);
    }, "1");
  }
}
