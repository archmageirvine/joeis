package irvine.oeis.a371;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371452 Number of connected components of the prime indices of the binary indices of n.
 * @author Gregory Morse
 */
public class A371452 extends LambdaSequence {

  /** Construct the sequence. */
  public A371452() {
    super(1, n -> {
      final List<Z> components = new ArrayList<>();
      for (long m = n; m != 0; m &= m - 1) {
        Z v = Z.valueOf(Long.numberOfTrailingZeros(m) + 1);
        final Iterator<Z> it = components.iterator();
        while (it.hasNext()) {
          final Z u = it.next();
          if (!v.gcd(u).isOne()) {
            v = v.lcm(u);
            it.remove();
          }
        }
        components.add(v);
      }
      return Z.valueOf(components.size());
    });
  }
}
