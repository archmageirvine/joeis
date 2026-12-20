package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356515 For any n &gt;= 0, let x_n(1) = n, and for any b &gt; 1, x_n(b) is the sum of digits of x_n(b-1) in base b; x_n is eventually constant, with value a(n).
 * @author Gregory Morse
 */
public class A356515 extends LambdaSequence {

  /** Construct the sequence. */
  public A356515() {
    super(0, n -> {
      long v = n;
      for (long base = 2; v >= base; ++base) {
        v = Functions.DIGIT_SUM.l(base, v);
      }
      return Z.valueOf(v);
    });
  }
}
