package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378820 a(n) is the number of distinct nondegenerate triangles whose sides are divisors of n.
 * @author Gregory Morse
 */
public class A378820 extends LambdaSequence {

  /** Construct the sequence. */
  public A378820() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      long count = 0;
      for (int k = 0; k < d.length; ++k) {
        int i = 0;
        int j = k;
        while (i <= j) {
          if (d[i].add(d[j]).compareTo(d[k]) > 0) {
            count += j - i + 1;
            --j;
          } else {
            ++i;
          }
        }
      }
      return Z.valueOf(count);
    });
  }
}
