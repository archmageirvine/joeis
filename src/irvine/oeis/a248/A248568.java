package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A248568 Least positive integer m such that phi(m+n) divides m, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A248568 extends LambdaSequence {

  /** Construct the sequence. */
  public A248568() {
    super(1, n -> {
      long m = 1;
      while (m % Functions.PHI.l(m + n) != 0) {
        ++m;
      }
      return Z.valueOf(m);
    });
  }
}
