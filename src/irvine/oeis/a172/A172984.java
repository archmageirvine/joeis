package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A172984 For n &lt;= 18, a(n) = Fibonacci(n) mod 5, using representatives {5,1,2,3,4} (i.e., 5 instead of the usual 0), and a(19)=2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A172984 extends FiniteSequence {

  /** Construct the sequence. */
  public A172984() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 18; ++k) {
      add(Z.valueOf((Functions.FIBONACCI.l(k) - 1) % 5 + 1));
    }
    add(Z.TWO); // exceptional last term by definition
  }
}
