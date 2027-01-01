package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A231813 Number of iterations of A046665(n) = (greatest prime divisor of n) - (least prime divisor of n) [with A046665(1) = 0] required to reach zero.
 * @author Gregory Morse
 */
public class A231813 extends LambdaSequence {

  /** Construct the sequence. */
  public A231813() {
    super(0, n -> {
      long m = n;
      long count = 0;
      while (m != 0) {
        ++count;
        m = m == 1 ? 0 : Functions.GPF.l(m) - Functions.LPF.l(m);
      }
      return Z.valueOf(count);
    });
  }
}
