package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323075 The fixed point reached when map x -&gt; 1+(x-(largest divisor d &lt; x)) is iterated, starting from x = n.
 * @author Gregory Morse
 */
public class A323075 extends LambdaSequence {

  /** Construct the sequence. */
  public A323075() {
    super(1, n -> {
      long m = n;
      while (m > 1) {
        final long d = m / Functions.LPF.l(m);
        if (d == 1) {
          break;
        }
        m -= d - 1;
      }
      return Z.valueOf(m);
    });
  }
}
