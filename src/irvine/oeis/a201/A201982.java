package irvine.oeis.a201;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A201982 Consider the numbers 0 &lt;= n &lt;= 999 whose decimal digits are represented by (a,b,c). Look at the cross product of the vectors (u,v,w) = (a,b,c)^(c,b,a) in 3-dimensional Euclidean space. Sequence gives numbers n such that the components u, v, w are &gt; = 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A201982 extends FiniteSequence {

  /** Construct the sequence. */
  public A201982() {
    super(1, FINITE, new Z[0]);
    for (int n = 0; n < 1000; ++n) {
      final int a = n / 100;
      final int b = n / 10 % 10;
      final int c = n % 10;
      // The first and last components of the cross product coincide.
      if (b * (a - c) >= 0 && c * c >= a * a) {
        add(Z.valueOf(n));
      }
    }
  }
}
