package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A320000 Square array A(n, k) read by descending antidiagonals: A(1, 1) = 2, A(1, k) = 1 for k &gt; 1, and for n &gt; 1, A(n, k) = Sum_{d|n, d&gt;=k} A010051(1+d)*[Sum_{i=0..valuation(n,1+d)} A((n/d)/((1+d)^i), 1+d)].
 * @author Gregory Morse
 */
public class A320000 extends LambdaArray {

  /** Construct the sequence. */
  public A320000() {
    super(1, 1, 1, -1, (n, k) -> {
      long count = 0;
      for (final Z m : InverseEuler.inversePhi(n)) {
        if (m.isOne() || Functions.LPF.z(m).compareTo(k) > 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
