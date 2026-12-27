package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;
import java.util.HashSet;
import java.util.Set;

/**
 * A096495 Number of distinct terms in the periodic part of the continued fraction for sqrt(prime(n)).
 * @author Gregory Morse
 */
public class A096495 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A096495() {
    super(1, new A000040(), p -> {
      final long n = p.longValueExact();
      final long root = Functions.SQRT.l(n);
      final Set<Long> seen = new HashSet<>();
      long m = 0;
      long d = 1;
      long a = root;
      do {
        m = d * a - m;
        d = (n - m * m) / d;
        a = (root + m) / d;
        seen.add(a);
      } while (a != 2 * root);
      return Z.valueOf(seen.size());
    });
  }
}
