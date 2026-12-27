package irvine.oeis.a085;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002072;
import irvine.oeis.a051.A051037;

/**
 * A085152 All prime factors of n and n+1 are &lt;= 5. (Related to the abc conjecture.).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085152 extends FiniteSequence {

  static List<Z> consecutive(final int primeIndex, final Sequence smooth, final int length) {
    final Z limit = new A002072().skip(primeIndex - 1).next();
    final List<Z> res = new ArrayList<>();
    int run = 1;
    Z t = smooth.next();
    while (t.compareTo(limit) <= 0) {
      final Z u = smooth.next();
      run = t.add(1).equals(u) ? run + 1 : 1;
      if (run >= length) {
        res.add(u.subtract(length - 1));
      }
      t = u;
    }
    return res;
  }

  /** Construct the sequence. */
  public A085152() {
    super(1, FINITE, consecutive(3, new A051037(), 2));
  }
}
