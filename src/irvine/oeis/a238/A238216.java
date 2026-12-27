package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A238216 Starting with a(1) = 3, a(2) = 5, a(n+1) is the smallest prime number greater than the previous term a(n) such that there exists k satisfying 1&lt;=k&lt;n, a(n+1) = 2*a(n) + a(k).
 * @author Georg Fischer, Gregory Morse
 */
public class A238216 extends FiniteSequence {

  /** Construct the sequence. */
  public A238216() {
    super(1, FINITE, new Z[0]);
    add(Z.THREE);
    add(Z.FIVE);
    while (true) {
      final Z twice = a(size()).multiply2();
      int j = 1;
      while (j < size() && !twice.add(a(j)).isPrime()) {
        ++j;
      }
      if (j == size()) {
        return;
      }
      add(twice.add(a(j)));
    }
  }
}
