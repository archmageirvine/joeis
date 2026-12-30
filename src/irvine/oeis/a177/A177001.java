package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a033.A033491;

/**
 * A177001 The number of 3x+1 steps in the Collatz iteration of A033491(n), the least number requiring n iterations.
 * @author Gregory Morse
 */
public class A177001 extends Sequence1 {

  private final Sequence mStarts = new A033491().skip();

  @Override
  public Z next() {
    Z x = mStarts.next();
    long count = 0;
    while (!x.equals(Z.ONE)) {
      if (x.isOdd()) {
        ++count;
      }
      x = Functions.COLLATZ.z(x);
    }
    return Z.valueOf(count);
  }
}
