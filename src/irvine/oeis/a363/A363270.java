package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363270 The result, starting from n, of Collatz steps x -&gt; (3x+1)/2 while odd, followed by x -&gt; x/2 while even.
 * @author Gregory Morse
 */
public class A363270 extends LambdaSequence {

  /** Construct the sequence. */
  public A363270() {
    super(1, n -> {
      Z x = Z.valueOf(n);
      while (x.isOdd()) {
        x = x.multiply(3).add(1).divide2();
      }
      return x.makeOdd();
    });
  }
}
