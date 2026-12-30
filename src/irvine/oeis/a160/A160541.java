package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A160541 Number of odd-then-even runs to reach 1 from n under the modified "3x+1" map: x -&gt; x/2 if x is even, x -&gt; (3x+1)/2 if x is odd.
 * @author Gregory Morse
 */
public class A160541 extends LambdaSequence {

  /** Construct the sequence. */
  public A160541() {
    super(1, n -> {
      Z x = Z.valueOf(n);
      long count = 0;
      while (!x.equals(Z.ONE)) {
        while (x.isOdd()) {
          x = Functions.COLLATZ.z(x).divide2();
        }
        x = x.makeOdd();
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
