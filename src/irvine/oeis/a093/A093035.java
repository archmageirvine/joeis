package irvine.oeis.a093;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A093035 Number of triples (d1,d2,d3) where each element is a divisor of n and d1 + d2 + d3 &lt;= n.
 * @author Gregory Morse
 */
public class A093035 extends LambdaSequence {

  /** Construct the sequence. */
  public A093035() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      long count = 0;
      for (final Z x : d) {
        int k = d.length;
        for (final Z y : d) {
          while (k > 0 && x.add(y).add(d[k - 1]).compareTo(Z.valueOf(n)) > 0) {
            --k;
          }
          count += k;
        }
      }
      return Z.valueOf(count);
    });
  }
}
