package irvine.oeis.a085;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a054.A054038;

/**
 * A085545 Smaller of number pairs from A054038 which together use all ten digits once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085545 extends FiniteSequence {

  /** Construct the sequence. */
  public A085545() {
    super(1, FINITE, new Z[0]);
    // Every term of A054038 has at least five digits, so each partner has exactly five.
    final A054038 seq = new A054038();
    final List<Integer> values = new ArrayList<>();
    int n;
    while ((n = seq.next().intValueExact()) < 100000) {
      values.add(n);
    }
    for (final int a : values) {
      for (final int b : values) {
        if (b > a && (Functions.SYNDROME.i(a) | Functions.SYNDROME.i(b)) == 1023) {
          add(Z.valueOf(a));
          break;
        }
      }
    }
  }
}
